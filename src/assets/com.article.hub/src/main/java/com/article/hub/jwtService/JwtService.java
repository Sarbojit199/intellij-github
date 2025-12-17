package com.article.hub.jwtService;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtService {


  private static final long  JWT_TOKEN_VALIDITY = 30L*24*60*60*1000;

  @Value("${jwt.secret:defaultSecretKeyForNetflixClonedefaultSecretKeyForNetflixClone}")
  private String secret;

 /* public static final String secret =
    "AFNVDSAEUVN384T47HTGHNBGFNOLNGVFEON498HGGNHBEO9WONVONVEINVESVNOOIVNOEGEGVNEOUCIIIIIIIIUVVIVBUUINUNONO77877GV";
*/
  public String generateToken(String username) {
    Map<String, Object> claims = new HashMap<>();


    return createToken(claims, username);
  }

  private String createToken(Map<String, Object> claims, String username){
    return Jwts.builder().claims(claims).subject(username).issuedAt(new Date(System.currentTimeMillis()))
      .expiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY))
      .signWith(getSigningKey())
      .compact();
  }



  private SecretKey getSigningKey(){

    return Keys.hmacShaKeyFor(secret.getBytes());
  }
  public String extractUsername(String token){
    return extractClaims(token, Claims::getSubject);   //when we generate token username as a subjec in token
  }

  public String getRoleFromToken(String token){
    return extractClaims(token, claims->claims.get("role", String.class));
  }

  public Date extractExpiration(String token){
    return extractClaims(token, Claims::getExpiration);
  }

  public <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = getAllClaimsFromToken(token);
    return claimsResolver.apply(claims);
  }
  private Claims getAllClaimsFromToken(String token){
    return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
  }


  private Boolean isTokenExpired(String token){
  //  final Date expiration = getExpirationDateFromToken(token);
    return extractExpiration(token).before(new Date());
  }




    public Boolean validateToken(String token, UserDetails userDetails){

    final String username = extractUsername(token);

      return(username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

}
