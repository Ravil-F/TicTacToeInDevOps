package com.example.tictactoe.domain.service;

public class AuthServiceImp implements AuthService {
    private final UserService userService;

    @Override
    public boolean registration(SingUpReqiest request){
        try{
            userService.registration(request);
            return true;
        }catch (RuntimeException e){
            return false;
        }

    @Override
    public UUID login(String authRequest){
            if(authRequest == null || !authRequest.startsWith("Basic ")){
                return null;
            }

            try{
                String stringBase64 = authRequest.substring(6);
                String decode  = new String(Base64.getDecoder().decode(stringBase64), StandardCharsets.UTF_8);
                String[] part = decode.split(":", 2);
                if(part.length != 2){
                    return null;
                }

                String login = part[0];
                String password = part[1];

               Optional<User> optional = userService.findByLogin(login);
                if(optional.isEmpty()){
                    return null;
                }

                User user = optional.get();
                if(!userService.checkPassword(user, password))
                    return null;

                return user.getId();
            }catch (RuntimeException e){
                throw new RuntimeException("Authorization error");
            }
}