
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IdadeTest {

    @Test
    void testIdade() {

        Idade idade = new Idade();

        int idade1 = 19;
        int idade2 = 17;
        int idade3 = 18;


        boolean resultado = idade.maiorIdade(idade1);
        boolean resultado2 = idade.maiorIdade(idade2);

        boolean resultado3 = idade.maiorIdade(idade3);

        assertEquals(true, resultado, "O resultado de 19 deve True");
        assertEquals(false, resultado2, "O resultado de 17 deve ser False");
        assertEquals(true, resultado3, "O resultado de 18 deve True");

    }



}