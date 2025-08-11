package com.ifpe.projetoCMA.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import com.ifpe.projetoCMA.controller.dto.request.CadastroRequest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tb_usuario")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Usuario não deve ser nulo")
	@Column(unique = true)
	private String usuario;

	@NotBlank(message = "Email não deve ser nulo")
	@Column(unique = true)
	private String email;

	@NotBlank(message = "Nome não deve ser nula")
	private String nome;

	@NotBlank(message = "Senha não deve ser nula")
	private String senha;

	@NotNull(message = "Data de nascimento nao deve ser nula")
	private OffsetDateTime dataNascimento;

	@NotBlank(message = "Gênero não deve ser nula")
	private String genero;

	// mapeamento de entidades

	@OneToMany(mappedBy = "professor")
	private Set<Turma> turmasCProfessor;

	@ManyToMany(mappedBy = "Alunos")
	private Set<Turma> turmasCAluno;

	@ManyToMany(mappedBy = "AlunosExpulsos")
	private Set<Turma> turmasRestritas;

	@ManyToMany(mappedBy = "usuarios")
	Set<Papel> Papeis;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	List<Notificacao> notificacao;

	@OneToOne(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
	private Questionario questionario;

	@OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
	List<Coreografia> coreografias;
	
	@OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
	List<CoreoDidatica> coreoDidaticas;

	@OneToMany(mappedBy = "autor", orphanRemoval = true, cascade = CascadeType.ALL)
	private List<Comentario> comentarios;

	@OneToMany(mappedBy = "autor", orphanRemoval = true, cascade = CascadeType.ALL)
	private List<Postagem> Postagens;

	public Usuario() {
		super();

		this.Papeis = new HashSet<Papel>();
		this.questionario = new Questionario(this);
		this.notificacao = new ArrayList<Notificacao>();
		this.turmasCAluno = new HashSet<Turma>();
		this.turmasRestritas = new HashSet<Turma>();
		this.turmasCProfessor = new HashSet<Turma>();
		this.coreografias = new ArrayList<Coreografia>();
		this.Postagens = new ArrayList<Postagem>();
		this.comentarios = new ArrayList<Comentario>();

	}

	public Usuario(CadastroRequest usuario) {
		this.usuario = usuario.usuario();
		this.nome = usuario.nome();
		this.email = usuario.email();
		this.senha = usuario.senha();
		this.Papeis = new HashSet<Papel>();
		this.questionario = new Questionario(this);
		this.notificacao = new ArrayList<Notificacao>();
		this.turmasCAluno = new HashSet<Turma>();
		this.turmasRestritas = new HashSet<Turma>();
		this.turmasCProfessor = new HashSet<Turma>();
		this.coreografias = new ArrayList<Coreografia>();
		this.Postagens = new ArrayList<Postagem>();
		this.comentarios = new ArrayList<Comentario>();
		this.dataNascimento = usuario.dataNascimento();
		this.genero = usuario.genero();
	}

	public String formatarData() {
		String data = "";

		if (dataNascimento.getDayOfMonth() < 10)
			data += "0" + dataNascimento.getDayOfMonth() + "/";
		else
			data += dataNascimento.getDayOfMonth() + "/";

		if (dataNascimento.getMonthValue() < 10)
			data += "0" + dataNascimento.getMonthValue() + "/";
		else
			data += dataNascimento.getMonthValue() + "/";

		data += dataNascimento.getYear();

		return data;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean addPapel(Papel papel) {
		return this.Papeis.add(papel);
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public Set<Papel> getPapeis() {
		return Papeis;
	}

	public void setPapeis(Set<Papel> papeis) {
		Papeis = papeis;
	}

	public List<Notificacao> getNotificacao() {
		return notificacao;
	}

	public void setNotificacao(List<Notificacao> notificacao) {
		this.notificacao = notificacao;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Questionario getQuestionario() {
		return questionario;
	}

	public void setQuestionario(Questionario questionario) {
		this.questionario = questionario;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Papeis, dataNascimento, email, genero, id, nome, senha, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(Papeis, other.Papeis) && Objects.equals(dataNascimento, other.dataNascimento)
				&& Objects.equals(email, other.email) && Objects.equals(genero, other.genero)
				&& Objects.equals(id, other.id) && Objects.equals(nome, other.nome)
				&& Objects.equals(senha, other.senha) && Objects.equals(usuario, other.usuario);
	}

	public Set<Turma> getTurmasCProfessor() {
		return turmasCProfessor;
	}

	public void setTurmasCProfessor(Set<Turma> turmasCProfessor) {
		this.turmasCProfessor = turmasCProfessor;
	}

	public Set<Turma> getTurmasCAluno() {
		return turmasCAluno;
	}

	public void setTurmasCAluno(Set<Turma> turmasCAluno) {
		this.turmasCAluno = turmasCAluno;
	}

	public List<Coreografia> getCoreografias() {
		return coreografias;
	}

	public void setCoreografias(List<Coreografia> coreografias) {
		this.coreografias = coreografias;
	}

	public List<Comentario> getComentarios() {
		return comentarios;
	}

	public void setComentarios(List<Comentario> comentarios) {
		this.comentarios = comentarios;
	}

	public List<Postagem> getPostagens() {
		return Postagens;
	}

	public void setPostagens(List<Postagem> postagens) {
		Postagens = postagens;
	}

	public Boolean addPostagem(Postagem postagens) {
		return this.Postagens.add(postagens);
	}

	public OffsetDateTime getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(OffsetDateTime dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public Set<Turma> getTurmasRestritas() {
		return turmasRestritas;
	}

	public void setTurmasRestritas(Set<Turma> turmasRestritas) {
		this.turmasRestritas = turmasRestritas;
	}

	public List<CoreoDidatica> getCoreoDidaticas() {
		return coreoDidaticas;
	}

	public void setCoreoDidaticas(List<CoreoDidatica> coreoDidaticas) {
		this.coreoDidaticas = coreoDidaticas;
	}

}
