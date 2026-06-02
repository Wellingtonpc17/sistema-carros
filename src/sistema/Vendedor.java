package sistema;

public class Vendedor extends Pessoa {
    private int codFunc;

    public Vendedor(String nome, int codFunc) {
        super(nome);
        this.codFunc = codFunc;
    }

    public int getCodFunc() {
        return codFunc;
    }

    public void setCodFunc(int codFunc) {
        this.codFunc = codFunc;
    }
}