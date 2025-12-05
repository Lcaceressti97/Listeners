package hn.com.tigo.util.jersey.helper;

import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.application.exception.AppException.Type;
import hn.com.tigo.util.jersey.security.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;

public class JwtTokenHelper {

    private static final String GLOBAL_TRANSACTION_ID = "GLOBAL_TRANSACTION_ID";

    private static final String USER_NAME_CLAIM = "USER";
    private static final String REALM_KEY = "REALMS";

    private static JwtTokenHelper jwTokenHelper = null;
    private Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    private JwtTokenHelper() {
    }

    public static JwtTokenHelper getInstance() {

        if (jwTokenHelper == null) {
            jwTokenHelper = new JwtTokenHelper();
        }
        return jwTokenHelper;
    }

    public String buildToken(final String[] realm, final String username, final String password,
            final long expirationMinutesLimit) {

        String transactionId = UUID.randomUUID().toString();

        Map<String, Object> claims = new HashMap<String, Object>();

        claims.put(USER_NAME_CLAIM, username);
        claims.put(GLOBAL_TRANSACTION_ID, transactionId);
        claims.put(REALM_KEY, realm);

        return Jwts
                .builder()
                .setSubject(username)
                .setExpiration(getExpirationDate(expirationMinutesLimit))
                .signWith(key)
                .addClaims(claims)
                .compact();
    }

    public User tokenToUser(String token) throws ExpiredJwtException, MalformedJwtException, AppException {
        JwtParser parser = Jwts
                .parser()
                .setSigningKey(key)
                .setSigningKey(key);

        try {

            Jws<Claims> claims = parser.parseClaimsJws(token);
            Claims body = claims.getBody();

            String claim = body.get(USER_NAME_CLAIM).toString();
            String transId = body.get(GLOBAL_TRANSACTION_ID).toString();
            @SuppressWarnings("unchecked")
            List<Object> list = (List<Object>) body.get(REALM_KEY);
            List<String> realms = new ArrayList<String>();

            for (Object object : list) {
                realms.add(object != null ? object.toString() : null);
            }

            return new User(claim, transId, realms.toArray(new String[0]));

        } catch (SignatureException e) {
            throw new AppException(Type.UNAUTHORIZED, e);
        } catch (UnsupportedJwtException e) {
            throw new AppException(Type.UNKNOW_ERROR, e);
        } catch (IllegalArgumentException e) {
            throw new AppException(Type.UNKNOW_ERROR, e);
        }

    }

    private Date getExpirationDate(long expirationMinutesLimit) {
        long currentTimeInMillis = System.currentTimeMillis();
        long expMilliSeconds = TimeUnit.MINUTES.toMillis(expirationMinutesLimit);
        return new Date(currentTimeInMillis + expMilliSeconds);
    }

}