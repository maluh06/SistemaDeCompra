package Entities;
import lombok.Getter;
import lombok.Setter;

public class Cliente {

    @Getter
    private int Id = 0;
    @Getter @Setter
    private String Nome;
    @Setter
    private String Cpf;
    @Getter @Setter
    private String Email;
    @Setter
    private String Senha;

}
