public class Aluno {
    private int matricula;
    private int codPessoa;
    private String nome;
    private String curso;
    private int periodo;

    public Aluno( int matr, int codPes, String nome) {
        this.matricula = matr;
        this.codPessoa = codPes;
        this.nome = nome;
    }
    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public int getCodPessoa() {
        return codPessoa;
    }
    public void setCodPessoa(int codPessoa) {
        this.codPessoa = codPessoa;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public int getPeriodo() {
        return periodo;
    }
    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean equals(Object obj) {
        Aluno outro = (Aluno)obj;
        return this.codPessoa == outro.codPessoa;
    }

    
}
