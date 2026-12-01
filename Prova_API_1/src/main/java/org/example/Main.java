import Classi.DatabaseManager;
import static java.lang.IO.readln;

void main()
{
    DatabaseManager db = new DatabaseManager();
    String risultato = "";
    while (true)
    {
        risultato = readln("Inserisci nome pokemon: ");
        if (risultato == "STOP")
            return;
        db.inserisciPokemon(risultato);
    }
}