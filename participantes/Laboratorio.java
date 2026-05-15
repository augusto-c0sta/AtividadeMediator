package participantes;

import mediator.MediadorClinica;

public class Laboratorio extends Participante {

    public Laboratorio(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public void receberMensagem(String mensagem) {

        System.out.println("[LABORATÓRIO] " + mensagem);

        System.out.println("[LABORATÓRIO] Exames realizados.");
        enviarMensagem("Resultados dos exames concluídos.");
    }
}