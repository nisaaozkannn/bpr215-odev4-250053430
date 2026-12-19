import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

public class Main {

    private static final String SARAY = "Saray";
    private static final String KADIPASA = "Kadıpaşa";
    private static final String OBA = "Oba";
    private static final String CIKCILLI = "Cikcilli";
    private static final String TOSMUR = "Tosmur";
    private static final String KESTEL = "Kestel";
    private static final String MAHMUTLAR = "Mahmutlar";
    private static final String KONAKLI = "Konaklı";
    private static final String TURKLER = "Türkler";
    private static final String AVSALLAR = "Avsallar";

    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 4 | Hayriye Nisa Özkan | 250053430");

        List<FaultTicket> tickets = new ArrayList<>();
        tickets.add(new FaultTicket(KESTEL, "Trafo arızası", 1));
        tickets.add(new FaultTicket(OBA, "Sokak lambası yanmıyor", 3));
        tickets.add(new FaultTicket(AVSALLAR, "Su borusu patladı", 1));
        tickets.add(new FaultTicket(TOSMUR, "Elektrik kesintisi", 2));
        tickets.add(new FaultTicket(KONAKLI, "Sinyal direği eğildi", 2));
        tickets.add(new FaultTicket(MAHMUTLAR, "Kablo koptu", 1));
        tickets.add(new FaultTicket(CIKCILLI, "Sayaç arızası", 3));
        tickets.add(new FaultTicket(TURKLER, "Pano yangını riski", 1));

        MinHeap<FaultTicket> customHeap = new MinHeap<>();
        Queue<FaultTicket> javaQueue = new PriorityQueue<>();

        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
            javaQueue.add(ticket);
        }

        List<FaultTicket> heapOrder = new ArrayList<>();
        List<FaultTicket> queueOrder = new ArrayList<>();

        System.out.println("\n--- Heap vs PriorityQueue ---");
        while (!customHeap.isEmpty() && !javaQueue.isEmpty()) {
            FaultTicket fromHeap = customHeap.removeMin();
            FaultTicket fromQueue = javaQueue.poll();
            heapOrder.add(fromHeap);
            queueOrder.add(fromQueue);
            System.out.println(fromHeap + "  |  " + fromQueue);
        }
        System.out.println("Sıralar aynı mı: " + heapOrder.equals(queueOrder));

        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
        }

        NeighborhoodGraph graph = buildGraph();
        System.out.println("\nBFS (Saray): " + graph.bfsorder(SARAY));
        System.out.println("DFS (Saray): " + graph.dfsorder(SARAY));
        System.out.println("En kısa yol Saray -> Mahmutlar: " + graph.shortestPath(SARAY, MAHMUTLAR));
        System.out.println("En kısa yol Saray -> Avsallar: " + graph.shortestPath(SARAY, AVSALLAR));

        System.out.println("\n--- Simülasyon ---");
        String currentLocation = SARAY;
        int totalRoadsPassed = 0;
        int completedTickets = 0;
        boolean roadsClosed = false;
        List<FaultTicket> postponedTickets = new ArrayList<>();

        while (!customHeap.isEmpty()) {
            FaultTicket ticket = customHeap.removeMin();
            List<String> path = graph.shortestPath(currentLocation, ticket.getNeighborhood());

            if (path.isEmpty()) {
                System.out.println("Talep " + ticket + " -> ulaşılamıyor, ertelendi");
                postponedTickets.add(ticket);
            } else {
                int roadsPassed = path.size() - 1;
                totalRoadsPassed += roadsPassed;
                currentLocation = ticket.getNeighborhood();
                System.out.println("Talep " + ticket + " | Rota: " + path + " | Geçilen yol: " + roadsPassed);
            }

            completedTickets++;
            if (completedTickets == 1 && !roadsClosed) {
                graph.removeRoad(TURKLER, AVSALLAR);
                graph.removeRoad(CIKCILLI, KESTEL);
                roadsClosed = true;
                System.out.println("DUYURU: Türkler-Avsallar ve Cikcilli-Kestel yolları kapatıldı.");
                System.out.println("Kapanma sonrası Saray -> Mahmutlar: " + graph.shortestPath(SARAY, MAHMUTLAR));
            }
        }

        Map<Integer, Integer> priorityCounts = new TreeMap<>();
        for (FaultTicket ticket : tickets) {
            int priority = ticket.getPriority();
            priorityCounts.put(priority, priorityCounts.getOrDefault(priority, 0) + 1);
        }

        System.out.println("\n--- Gün Sonu Özeti ---");
        System.out.println("Toplam geçilen yol sayısı: " + totalRoadsPassed);
        System.out.println("Ertelenen talepler: " + postponedTickets);
        System.out.println("Önceliklere göre talep sayıları: " + priorityCounts);
    }

    private static NeighborhoodGraph buildGraph() {
        NeighborhoodGraph graph = new NeighborhoodGraph();
        graph.addNeighborhood(SARAY);
        graph.addNeighborhood(KADIPASA);
        graph.addNeighborhood(OBA);
        graph.addNeighborhood(CIKCILLI);
        graph.addNeighborhood(TOSMUR);
        graph.addNeighborhood(KESTEL);
        graph.addNeighborhood(MAHMUTLAR);
        graph.addNeighborhood(KONAKLI);
        graph.addNeighborhood(TURKLER);
        graph.addNeighborhood(AVSALLAR);

        graph.addRoad(SARAY, KADIPASA);
        graph.addRoad(SARAY, OBA);
        graph.addRoad(SARAY, CIKCILLI);
        graph.addRoad(KADIPASA, KONAKLI);
        graph.addRoad(KONAKLI, TURKLER);
        graph.addRoad(TURKLER, AVSALLAR);
        graph.addRoad(OBA, CIKCILLI);
        graph.addRoad(OBA, TOSMUR);
        graph.addRoad(TOSMUR, KESTEL);
        graph.addRoad(KESTEL, MAHMUTLAR);
        graph.addRoad(CIKCILLI, KESTEL);

        return graph;
    }
}
