package vampirewargame.util;

import proyecto1.Player;


public class Reporte_ranking {
    private Player[] players;

    public Reporte_ranking(Player[] players){
        // copia defensiva
        this.players = players == null ? new Player[0] : players.clone();
        // ordenar recursively (simple recursive bubble)
        ordenarRecursivo(this.players, this.players.length);
    }

    private void ordenarRecursivo(Player[] arr, int n){
        if (n <= 1) return;
        for (int i=0;i<n-1;i++){
            if (arr[i] != null && arr[i+1] != null && arr[i].puntaje < arr[i+1].puntaje){
                Player tmp = arr[i]; arr[i] = arr[i+1]; arr[i+1] = tmp;
            }
        }
        ordenarRecursivo(arr, n-1);
    }

    public String getTextoRanking(){
        StringBuilder sb = new StringBuilder("RANKING:\n");
        for (int i=0;i<players.length;i++){
            if (players[i] == null) continue;
            sb.append((i+1) + ". " + players[i].usuario + " - " + players[i].puntaje + "\n");
        }
        return sb.toString();
    }
}
