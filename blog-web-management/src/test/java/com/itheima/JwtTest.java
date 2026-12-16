package com.itheima;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class JwtTest {
    /*生成Jwt令牌*/

    @Test
    public void testGenerateJwt(){
        Map<String, Object> dataMap=new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");

        String jwts =Jwts.builder().signWith(SignatureAlgorithm.HS256,"aXRoZWltYQ==")
                .addClaims(dataMap)/*添加自定义信息*/
                .setExpiration(new Date(System.currentTimeMillis()+3600*1000))/*设置时间*/
                .compact();/*生成令牌*/
        System.out.println(jwts);


    }
//    解析Jwt令牌
    @Test
    public void testParseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc4NTgxNTUyNH0.pPaZOJWtW2vYyGCzXV5l5wifw6H2LH6cDmD66zy5Pwo";
        Claims claims =Jwts.parser().setSigningKey("aXRoZWltYQ==")
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);

    }
}
