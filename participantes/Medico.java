package participantes;

import mediator.MediadorClinica;

public class Medico extends Participante {

    public Medico(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public void receberMensagem(String mensagem) {

        System.out.println("[MÉDICO] " + mensagem);

        System.out.println("[MÉDICO] Solicitando exames...");
        enviarMensagem("Solicitação de exames.");
    }
}