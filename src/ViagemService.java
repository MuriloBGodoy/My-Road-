import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ViagemService {
    private List<Viagem> viagens;
    private static final String FILE_NAME = "myroad_viagens.dat";

    public ViagemService() {
        this.viagens = carregar();
    }

    public void adicionarViagem(Viagem viagem) {
        viagens.add(viagem);
        salvar();
    }

    public List<Viagem> listarViagens() {
        return viagens;
    }

    public Optional<Viagem> buscarPorId(int id) {
        return viagens.stream().filter(v -> v.getId() == id).findFirst();
    }

    public void atualizarViagem(int id, Viagem novaViagem) {
        buscarPorId(id).ifPresent(v -> {
            viagens.remove(v);
            viagens.add(novaViagem);
            salvar();
        });
    }

    public void removerViagem(int id) {
        buscarPorId(id).ifPresent(v -> {
            viagens.remove(v);
            salvar();
        });
    }

    private void salvar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(viagens);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private List<Viagem> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Viagem>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
