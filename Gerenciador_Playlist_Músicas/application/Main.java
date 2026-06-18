package atividadefillebuffered2.Gerenciador_Playlist_Músicas.application;
import atividadefillebuffered2.Gerenciador_Playlist_Músicas.entities.Musica;

import java.io.*;
public class Main {
    public static void main(String[] args) {

        Musica musica1 = new Musica("Iron man", "Black Sabbath", 1970);
        Musica musica2 = new Musica("Master of puppets", "Metallica", 1989);
        Musica musica3 = new Musica("No one like you", "Scorpions", 1982);


        gravarPlaylist(musica1, musica2, musica3);


        lerPlaylist();
    }


    public static void gravarPlaylist(Musica... musicas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("minha_playlist.txt"))) {
            for (Musica musica : musicas) {
                writer.write(musica.toString());
                writer.newLine();
            }
            System.out.println("Playlist salva com sucesso no arquivo 'minha_playlist.txt'!");
        } catch (IOException e) {
            System.err.println("Erro ao salvar a playlist: " + e.getMessage());
        }
    }

    public static void lerPlaylist() {
        System.out.println("\n=== Lendo a playlist salva ===");
        try (BufferedReader reader = new BufferedReader(new FileReader("minha_playlist.txt"))) {
            String linha;
            int contador = 1;
            while ((linha = reader.readLine()) != null) {
                System.out.println("Música " + contador + ": " + linha);
                contador++;
            }
        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao ler a playlist: " + e.getMessage());
        }
    }
}
