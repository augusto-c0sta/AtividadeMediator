package participantes;

import mediator.MediadorClinica;

public class Recepcao extends Participante {

    public Recepcao(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public void receberMensagem(String mensagem) {

        System.out.println("[RECEPÇÃO] " + mensagem);

        if (mensagem.contains("Paciente chegou")) {
            System.out.println("[RECEPÇÃO] Iniciando atendimento...");
            enviarMensagem("Paciente encaminhado ao médico.");
        }

        if (mensagem.contains("Resultados prontos")) {
            System.out.println("[RECEPÇÃO] Finalizando atendimento do paciente.");
        }
    }
}