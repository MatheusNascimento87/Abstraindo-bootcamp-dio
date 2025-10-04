package auxiliares;

import java.time.LocalDate;

public class Mentorias extends Atividades{
    private String titulo;
    private String descricao;
    private LocalDate dataMentoria;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataMentoria() {
        return dataMentoria;
    }

    public void setDataMentoria(LocalDate dataMentoria) {
        this.dataMentoria = dataMentoria;
    }

    public int calcularXp(){
        return 0;
    }
}
