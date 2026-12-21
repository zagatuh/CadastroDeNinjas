package dev.java10x.CadastroDeNinjas.Ninjas;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entity transforma uma classe em uma entidade para BD
// JPA = Java Persistence API
@Entity
@Table(name = "tb_cadastro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NinjaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @Column(unique = true)
    private String email;
    private int idade;

    // @ManyToOne um ninja, pode possuir apenas uma única missao por vez
    @ManyToOne
    @JoinColumn(name = "id_missoes") // Foreign Key - Chave estrangeira
    private MissoesModel missoes;

}
