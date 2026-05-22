package auth.dispatcher.demo.dto;


//@Entity
public record UserDomainLink(
//        @Id
//        @GeneratedValue(strategy = GenerationType.AUTO)
        Long id,                 //id связи
        Long userId,             //id пользователя
        Long domainId,           //id информации
        String accessType        //тип доступа
) {
}