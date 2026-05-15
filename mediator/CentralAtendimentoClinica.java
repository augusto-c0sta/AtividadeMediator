package mediator;

import participantes.*;

public class CentralAtendimentoClinica implements MediadorClinica {

    private Recepcao recepcao;
    private Medico medico;
    private Enfermagem enfermagem;
    private Laboratorio laboratorio;
    private Paciente paciente;

    public void setRecepcao(Recepcao recepcao) {
        this.recepcao = recepcao;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public void setEnfermagem(Enfermagem enfermagem) {
        this.enfermagem = enfermagem;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @Override
    public void enviarMensagem(String mensagem, Participante remetente) {

        System.out.println("\n[CENTRAL DE ATENDIMENTO]");
        System.out.println("Mensagem recebida de "
                + remetente.getClass().getSimpleName()
                + ": " + mensagem);

        if (remetente instanceof Paciente) {

            recepcao.receberMensagem(
                    "Paciente chegou à clínica."
            );

        } else if (remetente instanceof Recepcao) {

            medico.receberMensagem(
                    "Paciente encaminhado para consulta."
            );

        } else if (remetente instanceof Medico) {

            enfermagem.receberMensagem(
                    "Preparar paciente para exame."
            );

        } else if (remetente instanceof Enfermagem) {

            laboratorio.receberMensagem(
                    "Realizar exames solicitados."
            );

        } else if (remetente instanceof Laboratorio) {

            recepcao.receberMensagem(
                    "Resultados prontos. Atendimento pode ser finalizado."
            );
        }
    }
}