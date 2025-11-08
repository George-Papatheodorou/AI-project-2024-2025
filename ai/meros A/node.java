public class node {
    private node parent;
    private state katastash;
    private int heuristic; // h(n)
    // gia na vroume to synoliko kostos exoume f(n) = g(n) + h(n)
    private int g; // to kostos mexri twra
    private int f; // to synoliko kostos

    /*public node(node parent,state kastash){
        this.parent=parent;
        this.katastash=katastash;
        if(katastash.get_varka()==0 && katastash.get_canibaloi_aristera()+katastash.get_iera_aristera()>0){
            this.heuristic=2;
        }else if(katastash.get_varka()==1 && katastash.get_canibaloi_aristera()+katastash.get_iera_aristera()>0){
            this.heuristic=1;
        }else if(katastash.get_canibaloi_aristera()+katastash.get_iera_aristera()==0){
            this.heuristic=0;
        }
    }*/

    /*public void check(){
        if (state.valid_state(katastash.get_iera_aristera(),katastash.get_canibaloi_aristera(),katastash.get_N())==false){
            
        }
    }
*/
    
    //diaforetikh eyretikh

    public node(node parent, state katastash) {
        //arxikopoihsh parent kai katastashs
        this.parent = parent;
        this.katastash = katastash;

        //ypologismos g(n)
        if (parent == null) { 
            this.g = 0; // gt molis ksekinhse to programma 
        } else {
            this.g = parent.g + 1; // +1 kinhsh 
        }

        //posoi einai aristera kai dexia, boatsize
        int posoi_aristera = katastash.get_canibaloi_aristera() + katastash.get_iera_aristera();
        int posoi_dexia = katastash.get_N()*2 - posoi_aristera;
        int varkasize = katastash.get_M();

        //vriskw eyretikh h(n)
        if (posoi_aristera == 0) {
            this.heuristic = 0;
        } else {
            int x;
            if (katastash.get_varka() == 1) { //otan varka aristera eyretikh = 1
                x = 1;
            } else { //otan varka deksia eyretikh = 2
                x = 2;
            } 
            int iera_dexia = katastash.get_N() - katastash.get_iera_aristera();
            int canibaloi_dexia = katastash.get_N() - katastash.get_canibaloi_aristera();
            // int x = (int) Math.ceil((double) posoi_aristera / varkasize); // posa taksidia xreiazontai gia na metaferthoun oloi xwris na mas noiazoun oi periorismoi
            if (!katastash.valid_state(katastash.get_iera_aristera(), katastash.get_canibaloi_aristera(), katastash.get_N()) ||
                !katastash.valid_state(iera_dexia, canibaloi_dexia, katastash.get_N())) {
                    x = x + 1;
            }
            this.heuristic = x;
        }

        //vriskw synoliko kostos f = g + h
        this.f = this.g + this.heuristic;
    }

    public int get_f() {
        return f;
    }

    public int get_heuristic() {
        return heuristic;
    }

    public int get_g() {
        return g;
    }

    public state get_katastash() {
        return katastash;
    }

    public node get_parent() {
        return parent;
    }

}

