package participantes;

import mediator.MediadorClinica;

public class Enfermagem extends Participante {

    public Enfermagem(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public void receberMensagem(String mensagem) {

        System.out.println("[ENFERMAGEM] " + mensagem);

        System.out.println("[ENFERMAGEM] Paciente preparado.");
        enviarMensagem("Paciente pronto para exames.");
    }
}