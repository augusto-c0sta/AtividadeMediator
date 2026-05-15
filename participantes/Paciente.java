package participantes;

import mediator.MediadorClinica;

public class Paciente extends Participante {

    private String nome;

    public Paciente(MediadorClinica mediador, String nome) {
        super(mediador);
        this.nome = nome;
    }

    @Override
    public void receberMensagem(String mensagem) {

        System.out.println("[PACIENTE " + nome + "] " + mensagem);
    }

    public void chegarNaClinica() {

        System.out.println("[PACIENTE " + nome + "] Cheguei para atendimento.");
        enviarMensagem("Paciente chegou.");
    }
}