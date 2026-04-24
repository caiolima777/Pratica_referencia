public class Testes {
    public static void main(String[] args) {
        Aluno aa = new Aluno(1111, 202020, "CAIO");
        Aluno bb = new Aluno(7777, 313131, "ERICK");
        Aluno cc = new Aluno(2222, 202020, "IAN");
        Aluno dd = new Aluno(3333, 202020, "LUIZ");
        Aluno ee = new Aluno(4444, 202020, "JULIA");

        Celula<Aluno> c1 = new Celula<>(aa);
        Celula<Aluno> c2 = new Celula<>(bb);
        Celula<Aluno> c3 = new Celula<>(cc);
        Celula<Aluno> c4 = new Celula<>(dd);
        Celula<Aluno> c5 = new Celula<>(ee);

        c1.setProximo(c2);
        c2.setProximo(c3);
        c3.setProximo(c4);
        c4.setProximo(c5);
        c5.setProximo(null);

        imprimirCadeia(c1);
    }

    public static void imprimirCadeia(Celula<Aluno> inicio) {
        Celula<Aluno> atual = inicio;
        while (atual != null) {
            System.out.println(atual.getItem());
            atual = atual.getProximo();
        }
    }

    public static boolean jaIncluido(Celula<Aluno> inicio, Aluno a) {
        Celula<Aluno> atual = inicio;
        while (atual != null) {
            if (atual.getItem().equals(a)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }
}
