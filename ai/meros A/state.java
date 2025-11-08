import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

public class state {
    private int N; // plythos kaniballon kai iera
    private int K; // megistos arithmos metakoinhsewn varkas
    private int M; // xwritikothta ths varkas
    private int canibaloi_aristera;
    private int iera_aristera;
    private int canibaloi_dexia = 0;
    private int iera_dexia = 0;
    private int varka;//otan h varka einai 1 einai aristera kai otan h varka einai 0 einai dexia
    private int vcounter;// metraei poses fores oi varka exei diasxhsei ton potamo oste na mhn xeprasei to k


    public state(int N, int M,int K) {
        this.N=N;
        this.M=M;
        this.K=K;
        this.canibaloi_aristera=N;
        this.iera_aristera=N;
        this.varka=1;
        this.vcounter=0;
    }

    public static boolean valid_state(int iera_aristera, int canibaloi_aristera, int N){
            int iera_dexia = N - iera_aristera;
            int canibaloi_dexia = N - canibaloi_aristera;

            if (iera_aristera < 0 || canibaloi_aristera < 0 || iera_aristera > N || canibaloi_aristera > N) {
                return false;
            }else if (iera_aristera > 0 && iera_aristera < canibaloi_aristera) {
                return false;
            }else if (iera_dexia > 0 && iera_dexia < canibaloi_dexia) {
                return false;
            }else{
                return true;
            }
    }

    public int get_canibaloi_aristera() {
        return canibaloi_aristera;
    }
    
    public void set_canibaloi_aristera(int ca) {
        this.canibaloi_aristera = ca;
    }

    public int get_canibaloi_dexia() {
        return canibaloi_dexia;
    }

    public void set_canibaloi_dexia(int cd) {
        this.canibaloi_dexia = cd;
    }

    public int get_iera_aristera() {
        return iera_aristera;
    }

    public void set_iera_aristera(int ia) {
        this.iera_aristera = ia;
    }

    public int get_iera_dexia() {
        return iera_dexia;
    }

    public void set_iera_dexia(int Id) {
        this.iera_dexia = Id;
    }

    public int get_N() {
        return N;
    }

    public int get_M() {
        return M;
    }

    public int get_varka() {
        return varka;
    }

    public int get_vcounter() {
        return vcounter;
    }

    public List<state> NextStates() {
        List<state> next = new ArrayList<>();
        
        int kateythynsh;
        if (this.varka == 1) { // an h varka einai aristera
            kateythynsh = -1; // paei deksia
        } else { // an h varka einai deksia
            kateythynsh = 1; // paei aristera
        }
        
            for (int i = 0; i <= this.M; i++) { // i = canibaloi
                for (int j = 0; j <= this.M - i; j++) { // j = iera

                    state nea = new state(this.N, this.M, this.K);

                    if (kateythynsh == -1) { //dhladh an h varka einai aristera kai paei deksia
                        nea.canibaloi_aristera = this.canibaloi_aristera - i;
                        nea.iera_aristera = this.iera_aristera - j;

                        nea.canibaloi_dexia = this.canibaloi_dexia + i; 
                        nea.iera_dexia = this.iera_dexia + j;

                        nea.varka = 0; //giati h varka phge deksia
                    } else { // dhladh an h varka einai deksia kai paei aristera
                        nea.canibaloi_aristera = this.canibaloi_aristera + i;
                        nea.iera_aristera = this.iera_aristera + j;

                        nea.canibaloi_dexia = this.canibaloi_dexia - i; 
                        nea.iera_dexia = this.iera_dexia - j;

                        nea.varka = 1; //giati h varka phge aristera
                    }
                    
                    nea.vcounter = this.vcounter + 1;

                    if (valid_state(nea.iera_aristera, nea.canibaloi_aristera, this.N) &&
                        valid_state(nea.iera_dexia, nea.canibaloi_dexia, this.N)) {
                            next.add(nea);
                    }
                }
            }
        return next;
    }
    
    public state AStar() {
        List<node> frontier = new ArrayList<>(); // ousiastika to open set gia thn a star
        HashSet<state> closedSet = new HashSet<>();

        if (this.get_canibaloi_aristera() == 0 && this.get_iera_aristera() == 0) {
            return this; // telos
        }

        node start = new node(null, this); //arxikos komvos dld null parent
        frontier.add(start);

        while (!frontier.isEmpty()) {
            node komvostwra = mikroterokostos(frontier);
            frontier.remove(komvostwra);
            state katastashtwra = komvostwra.get_katastash();

            if (katastashtwra.get_canibaloi_aristera() == 0 && katastashtwra.get_iera_aristera() == 0 ) {
                return katastashtwra; //dld telikh katastash
            }

            closedSet.add(katastashtwra);

            List<state> nextstates = katastashtwra.NextStates();
            for (state next : nextstates) {
                if (closedSet.contains(next)) {
                    continue;
                }
                node komvos = new node(komvostwra, next); // dhmiourgoume epomeno komvo

                boolean bestpath = false;
                for (node komv : frontier) {
                    if (komv.get_katastash().equals(next) && komv.get_f() <= komvos.get_f()) {
                        bestpath = true;
                        break;
                    }
                }
                if (!bestpath) {
                    frontier.add(komvos);
                }
            }
        }
        return null;
    }

    private node mikroterokostos(List<node> frontier) {
        node best = frontier.get(0); // arxikopoihsh prwtou komvou ws kalyteros
        for (node n : frontier) {
            if (n.get_f() < best.get_f()) {
                best = n;
            }
        }
        return best;
    }

    // epeidh m vgainei perierga to apotelesma ftiaxnw toString gia thn ektypwsh



}