package in.mtk.cartify.config;

import in.mtk.cartify.entity.CustomUserDetails;
import in.mtk.cartify.service.CustomUserDetailsService;
import in.mtk.cartify.service.JWTService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JWTAuthFilter extends OncePerRequestFilter {

    private final CustomUserDetailsService customUserDetailsService;
    private final JWTService jwtService;
    private final JwtEntryPointException jwtEntryPointException;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");

        if(header==null || !header.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }

        try {

            String token = header.substring(7);

            String email = jwtService.extractEmail(token);

            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                CustomUserDetails customUserDetails =
                        customUserDetailsService.loadUserByUsername(email);
                if (jwtService.validateToken(token, customUserDetails)) {
                    Authentication authentication =
                            new UsernamePasswordAuthenticationToken(
                                    customUserDetails,
                                    null,
                                    customUserDetails.getAuthorities()
                            );
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
            filterChain.doFilter(request, response);
        }catch (ExpiredJwtException e){
            jwtEntryPointException.commence(request,response, new BadCredentialsException("JWT token has expired",e));
        }catch (MalformedJwtException | UnsupportedJwtException | SignatureException | IllegalArgumentException e
        ){
            jwtEntryPointException.commence(request,response,new BadCredentialsException("Invalid JWT token",e));
        }
    }


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        boolean skip = request.getServletPath().startsWith("/api/auth/");
        System.out.println("JWT Filter skipped: " + skip);
        return skip;
    }
}
