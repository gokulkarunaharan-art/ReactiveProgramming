package com.gokul.SpringReactiveProgramming;

import com.gokul.SpringReactiveProgramming.model.User;
import com.gokul.SpringReactiveProgramming.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

@DataR2dbcTest
@RequiredArgsConstructor
public class SampleTest {

    UserRepository repository;

//    @Test
//    public void testFindByUserId(){
//        Mono<User> userMono = repository.findUserById(17).switchIfEmpty(Mono.error(new UserPrincipalNotFoundException("User not found")));
//
//        userMono.subscribe(user->{
//            System.out.println(user.getFirstName());
//        });
//    }
//
//    @Test
//    public void testFindByUserIdName(){
//        Mono<User> userMono = repository.findUserById(2);
//        Mono<String> userNameMono = userMono.map(user->{
//            return user.getFirstName();
//        });
//        userNameMono.subscribe(username->{
//            System.out.println(username);
//        });
//    }

    @Test
    public void  testFindAll(){
        Flux<User> users = repository.findAll();
        users.subscribe(user -> {
            System.out.println(user.getFirstName());
        });
    }

    @Test
    public void testFindAllList(){
        Flux<User> users = repository.findAll();
        Mono<List<User>> usersList = users.collectList();
        usersList.subscribe(list->{
            list.forEach(
                    element-> System.out.println(element.getFirstName())
            );
        });
    }

    @Test
    public void testFilterByName(){
        Flux<User> users = repository.findAll().filter(user -> user.getFirstName().equals("abinesh"));
        users.subscribe(user -> System.out.println(user.getFirstName()));
    }

    @Test
    public void testFilterByNameFirst(){
        Mono<User> userMono = repository.findAll().filter(user -> user.getFirstName().equals("abinesh")).next();
        userMono.subscribe(user -> System.out.println(user.getFirstName()));
    }

    @Test
    public void testFilterDuplicateHandleException(){
        Mono<User> userMono = repository.findAll().filter(user -> user.getFirstName().equals("abinesh")).single();

        userMono.subscribe(user-> System.out.println(user.getFirstName()),throwable -> System.out.println("Error occured "+throwable.getMessage()));
    }

    @Test
    public void testFilterNoElementHandleException(){
        Mono<User> userMono = repository.findAll().filter(user -> user.getFirstName().equals("harry")).single();

        userMono.subscribe(user -> System.out.println(user.getFirstName()),throwable -> System.out.println("Error occured "+throwable.getMessage()));
    }
}