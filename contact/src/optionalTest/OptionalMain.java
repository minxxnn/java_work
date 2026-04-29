package optionalTest;

import java.util.Optional;

public class OptionalMain {
    //Optional 사용X
    static String findEmailWithoutOptional(String name) {
        if (name.equals("원영")) return "WON@ex.com";
        return null;
    }

    //Optional 사용O
    static Optional<String> findEmailWithOptional(String name) {
        //확실하게 null이 아닌경우
        if (name.equals("원영")) return Optional.of("WON@ex.com");
        return Optional.empty();
    }

    public static void main(String[] args) {
        //Optional 사용하지 않는 경우
        String email = findEmailWithoutOptional("유진");
        if (email != null) {
            System.out.println(email.toUpperCase());
        } else {
            //null 값을 리턴받을 경우
            System.out.println("이메일이 없어요");
        }

        //Optional 사용한 경우
        //Optional<String> result = findEmailWithoutOptional("dkdldb");

        //1.null 값 확인(isPresent() : null 아닌 경우
        //if (result.isPresent()) {
        //    System.out.println(result.get().toUpperCase());
        //} else {
        //    System.out.println("이메일 비어있음");
        }

        //2.orElse()를 사용하는 경우
        //System.out.println("orElse()를 사용 할 때");
       // System.out.println(result.orElse("없음"));

    }


