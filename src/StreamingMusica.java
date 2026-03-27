import java.util.ArrayList;
import java.util.Scanner;

// ===== CLASSE MUSICA =====
class Musica {

    String titulo;
    String artista;
    int duracaoSegundos;
    String genero;

    void exibir() {
        System.out.println(titulo + " | " + artista + " | " + getDuracaoFormatada() + " | " + genero);
    }

    String getDuracaoFormatada() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return minutos + ":" + String.format("%02d", segundos);
    }

    boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }
}

// ===== CLASSE PLAYLIST =====
class Playlist {

    String nome;
    ArrayList<Musica> musicas = new ArrayList<>();

    void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Música adicionada!");
    }

    void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            musicas.remove(indice);
            System.out.println("Música removida!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
            return;
        }

        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }
}

// ===== CLASSE USUARIO =====
class Usuario {

    String nome;
    ArrayList<Playlist> playlists = new ArrayList<>();

    void criarPlaylist(String nome) {
        Playlist p = new Playlist();
        p.nome = nome;
        playlists.add(p);
        System.out.println("Playlist criada!");
    }

    Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        }
        return null;
    }

    void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist.");
            return;
        }

        for (int i = 0; i < playlists.size(); i++) {
            System.out.println((i + 1) + ". " + playlists.get(i).nome);
        }
    }
}

// ===== CLASSE PRINCIPAL =====
public class StreamingMusica {

    static ArrayList<Musica> biblioteca = new ArrayList<>();
    static Usuario usuario = new Usuario();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        usuario.nome = "Aluno";

        int opcao;

        do {
            menu();
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1: cadastrarMusica(); break;
                case 2: listarMusicas(); break;
                case 3: buscar(); break;
                case 4: criarPlaylist(); break;
                case 5: gerenciarPlaylist(); break;
                case 6: estatisticas(); break;
            }

        } while (opcao != 0);
    }

    static void menu() {
        System.out.println("\n=== STREAMING ===");
        System.out.println("1 - Cadastrar música");
        System.out.println("2 - Listar músicas");
        System.out.println("3 - Buscar");
        System.out.println("4 - Criar playlist");
        System.out.println("5 - Gerenciar playlists");
        System.out.println("6 - Estatísticas");
        System.out.println("0 - Sair");
    }

    static void cadastrarMusica() {

        Musica m = new Musica();

        System.out.print("Título: ");
        m.titulo = scanner.nextLine();

        System.out.print("Artista: ");
        m.artista = scanner.nextLine();

        System.out.print("Duração: ");
        m.duracaoSegundos = Integer.parseInt(scanner.nextLine());

        System.out.print("Gênero: ");
        m.genero = scanner.nextLine();

        biblioteca.add(m);

        System.out.println("Música cadastrada!");
    }

    static void listarMusicas() {
        if (biblioteca.isEmpty()) {
            System.out.println("Nenhuma música.");
            return;
        }

        for (Musica m : biblioteca) {
            m.exibir();
        }
    }

    static void buscar() {
        System.out.print("Buscar: ");
        String busca = scanner.nextLine();

        for (Musica m : biblioteca) {
            if (m.contemTitulo(busca) || m.contemArtista(busca)) {
                m.exibir();
            }
        }
    }

    static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();
        usuario.criarPlaylist(nome);
    }

    static void gerenciarPlaylist() {

        usuario.listarPlaylists();

        System.out.print("Escolha playlist: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;

        Playlist p = usuario.getPlaylist(idx);

        if (p == null) {
            System.out.println("Playlist inválida");
            return;
        }

        System.out.println("1 - Adicionar música");
        System.out.println("2 - Remover música");
        System.out.println("3 - Listar músicas");

        int op = Integer.parseInt(scanner.nextLine());

        if (op == 1) {
            listarMusicas();
            System.out.print("Escolha música: ");
            int m = Integer.parseInt(scanner.nextLine()) - 1;
            p.adicionarMusica(biblioteca.get(m));
        }

        if (op == 2) {
            p.listarMusicas();
            System.out.print("Remover qual: ");
            int m = Integer.parseInt(scanner.nextLine()) - 1;
            p.removerMusica(m);
        }

        if (op == 3) {
            p.listarMusicas();
        }
    }

    static void estatisticas() {
        System.out.println("Total músicas: " + biblioteca.size());
    }
}