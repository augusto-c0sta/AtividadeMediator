package mediator;

import participantes.Participante;

public interface MediadorClinica {

    void enviarMensagem(String mensagem, Participante remetente);

}