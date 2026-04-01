//package com.gokul.SpringReactiveProgramming.repository;
//
//import com.gokul.SpringReactiveProgramming.model.User;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class UserRepositoryImpl implements UserRepository{
//
//
//    Map<Integer,User> users = new HashMap<>();
//
//    public UserRepositoryImpl() {
//        users.put(1, User.builder().id(1).firstName("mahshoq").lastName("mohammed").designation("intern").build());
//        users.put(2, User.builder().id(2).firstName("ajaya").lastName("krishna").designation("worker").build());
//        users.put(3, User.builder().id(3).firstName("gokul").lastName("karunaharan").designation("intern").build());
//        users.put(4, User.builder().id(4).firstName("abinesh").lastName("ravichandran").designation("intern").build());
//        users.put(5, User.builder().id(4).firstName("abinesh").lastName("ravichandran").designation("intern").build());
//
//    }
//
//
//    public Mono<User> findUserById(Integer id){
//            return this.findAll().filter(user -> user.getId() == id).next();
//    }
//
//    public Flux<User> findAll(){
//        return Flux.fromIterable(users.values());
//    }
//}
