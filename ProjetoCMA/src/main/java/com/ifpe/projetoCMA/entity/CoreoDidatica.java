package com.ifpe.projetoCMA.entity;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;
import com.ifpe.projetoCMA.controller.dto.MaterialDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;
import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;
import com.ifpe.projetoCMA.controller.dto.RecursosIndividuaDTO;
import com.ifpe.projetoCMA.controller.dto.request.CoreoDidaticaRequest;
import com.ifpe.projetoCMA.controller.dto.response.CoreoDidaticaResponse;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class CoreoDidatica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "professor_id")
	private Usuario professor;

	@ManyToOne
	@JoinColumn(name = "turma_id")
	private Turma turmaproprietaria;

	private String nomeDisciplina;

	private Boolean permissaoacesso;

	private String metaaprendizagem;

	private String metodologiaativa;

	private String conteudo;

	private int quantidadeaulas;

	private int duracaoaula;

	private String modalidadeaula;

	private String opsfpip;
	
	private OffsetDateTime dataCricao;
	
	@OneToMany(mappedBy = "coreodidatica", cascade = CascadeType.ALL)
	private List<Materiais> materiais;

	@OneToMany(mappedBy = "coreodidatica", cascade = CascadeType.ALL)
	private List<Plataforma> prataformasdigitais;

	@OneToMany(mappedBy = "coreodidatica", cascade = CascadeType.ALL)
	private List<Momento> momentos;

	@OneToMany(mappedBy = "coreodidatica", cascade = CascadeType.ALL)
	private List<RecursosIndividua> recursosIndividua;

	@OneToMany(mappedBy = "coreodidatica", cascade = CascadeType.ALL)
	private List<Aspectos> aspectos;

	public CoreoDidatica() {
	}

	public CoreoDidatica(CoreoDidaticaRequest request, Usuario professor, Turma turma) {
		this.professor = professor;
		this.turmaproprietaria = turma;

		this.metaaprendizagem = request.metaaprendizagem();
		this.metodologiaativa = request.metodologiaativa();
		this.conteudo = request.conteudo();
		this.nomeDisciplina = request.nomeDisciplina();
		this.quantidadeaulas = request.quantidadeaulas();
		this.duracaoaula = request.duracaoaula();
		this.modalidadeaula = request.modalidadeaula();
		this.opsfpip = request.opsfpip();
		this.permissaoacesso = false;

	}

	public String formatarTempo() {
		
		String data = dataCricao.getDayOfMonth() + "/";
		
		if(dataCricao.getMonthValue()<10) {
			data += "0"+ dataCricao.getMonthValue() + "/";
		}else data += dataCricao.getMonthValue() + "/";
			data += dataCricao.getYear();
		
		return data;
	}
	
	public CoreoDidaticaResponse toResponse() {
		
		List<MaterialDTO> materiaisdto = null;
		if(materiais != null)materiaisdto = materiais.stream().map(x -> x.toResponse()).collect(Collectors.toList());

		List<PlataformaDTO> prataformasdigitaisdto = null;
		if(prataformasdigitais != null) prataformasdigitaisdto = prataformasdigitais.stream().map(x -> x.toResponse())
				.collect(Collectors.toList());

		List<MomentoDTO> momentosdto = null;
		if(momentos != null) momentosdto = momentos.stream().map(x -> x.toResponse()).collect(Collectors.toList());
		;

		List<RecursosIndividuaDTO> recursosIndividuadto = null;
		if(recursosIndividua != null) recursosIndividuadto = recursosIndividua.stream().map(x -> x.toResponse())
				.collect(Collectors.toList());

		List<AspectosDTO> aspectosdto = null;
		if(aspectos != null) aspectosdto = aspectos.stream().map(x -> x.toResponse()).collect(Collectors.toList());

		return new CoreoDidaticaResponse(this.id, this.metaaprendizagem, this.metodologiaativa, this.conteudo,
				this.quantidadeaulas, this.duracaoaula, this.modalidadeaula, this.opsfpip,
				this.turmaproprietaria.getAlunos().size(), this.professor.getNome(), this.nomeDisciplina, materiaisdto,
				prataformasdigitaisdto, momentosdto, recursosIndividuadto, aspectosdto, formatarTempo());
	}

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Usuario getProfessor() {
		return professor;
	}

	public void setProfessor(Usuario professor) {
		this.professor = professor;
	}

	public Turma getTurmaproprietaria() {
		return turmaproprietaria;
	}

	public void setTurmaproprietaria(Turma turmaproprietaria) {
		this.turmaproprietaria = turmaproprietaria;
	}

	public String getNomeDisciplina() {
		return nomeDisciplina;
	}

	public void setNomeDisciplina(String nomeDisciplina) {
		this.nomeDisciplina = nomeDisciplina;
	}

	public Boolean getPermissaoacesso() {
		return permissaoacesso;
	}

	public void setPermissaoacesso(Boolean permissaoacesso) {
		this.permissaoacesso = permissaoacesso;
	}

	public String getMetaaprendizagem() {
		return metaaprendizagem;
	}

	public void setMetaaprendizagem(String metaaprendizagem) {
		this.metaaprendizagem = metaaprendizagem;
	}

	public String getMetodologiaativa() {
		return metodologiaativa;
	}

	public void setMetodologiaativa(String metodologiaativa) {
		this.metodologiaativa = metodologiaativa;
	}

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

	public int getQuantidadeaulas() {
		return quantidadeaulas;
	}

	public void setQuantidadeaulas(int quantidadeaulas) {
		this.quantidadeaulas = quantidadeaulas;
	}

	public int getDuracaoaula() {
		return duracaoaula;
	}

	public void setDuracaoaula(int duracaoaula) {
		this.duracaoaula = duracaoaula;
	}

	public String getModalidadeaula() {
		return modalidadeaula;
	}

	public void setModalidadeaula(String modalidadeaula) {
		this.modalidadeaula = modalidadeaula;
	}

	public String getOpsfpip() {
		return opsfpip;
	}

	public void setOpsfpip(String opsfpip) {
		this.opsfpip = opsfpip;
	}

	public List<Materiais> getMateriais() {
		return materiais;
	}

	public void setMateriais(List<Materiais> materiais) {
		this.materiais = materiais;
	}

	public List<Plataforma> getPrataformasdigitais() {
		return prataformasdigitais;
	}

	public void setPrataformasdigitais(List<Plataforma> prataformasdigitais) {
		this.prataformasdigitais = prataformasdigitais;
	}

	public List<Momento> getMomentos() {
		return momentos;
	}

	public void setMomentos(List<Momento> momentos) {
		this.momentos = momentos;
	}

	public List<RecursosIndividua> getRecursosIndividua() {
		return recursosIndividua;
	}

	public void setRecursosIndividua(List<RecursosIndividua> recursosIndividua) {
		this.recursosIndividua = recursosIndividua;
	}

	public List<Aspectos> getAspectos() {
		return aspectos;
	}

	public void setAspectos(List<Aspectos> aspectos) {
		this.aspectos = aspectos;
	}

	public OffsetDateTime getDataCricao() {
		return dataCricao;
	}

	public void setDataCricao(OffsetDateTime dataCricao) {
		this.dataCricao = dataCricao;
	}

}
