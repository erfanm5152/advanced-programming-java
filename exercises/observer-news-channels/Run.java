import java.util.Date;

/**
 * The type Run.
 */
public class Run {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        // create clubs
        Club club1 = new Club("BARCELONA");
        Club club2 = new Club("PSG");
        Club club3 = new Club("JUVENTUS");
        Club club4 = new Club("LIVERPOOL");
        Club club5 = new Club("REAL MADRID");

        // create players
        Player player1 = new Player("LIONEL", "MESSI", "1234", 33);
        Player player2 = new Player("ANTOINE", "GRIEZMANN", "5678", 30);
        Player player3 = new Player("CRISTIANO", "RONALDO", "8910", 36);
        Player player4 = new Player("GIANLUIGI", "BUFFON", "1113", 40);
        Player player5 = new Player("NEYMAR", "JUNIOR", "1112", 30);
        Player player6 = new Player("ANGEL", "DI MARIA", "1114", 33);
        Player player7 = new Player("MOHAMED", "SALAH", "1115", 29);
        Player player8 = new Player("SADIO", "MANE", "1116", 29);

        // create matches
        Match match1 = new Match(club1, club5, new Date(2020, 3, 15, 21, 30));
        Match match2 = new Match(club1, club2, new Date(2020, 6, 20, 22, 30));
        Match match3 = new Match(club2, club1, new Date(2020, 6, 20, 22, 30));
        Match match4 = new Match(club3, club5, new Date(2020, 1, 22, 21, 0));
        Match match5 = new Match(club3, club4, new Date(2020, 7, 30, 22, 0));
        Match match6 = new Match(club4, club3, new Date(2020, 7, 30, 22, 0));
        Match match7 = new Match(club4, club5, new Date(2020, 12, 5, 23, 30));

        // create followers
        Follower follower1 = new Follower("a", "a", "0", 15);
        Follower follower2 = new Follower("b", "b", "1", 19);
        Follower follower3 = new Follower("c", "c", "2", 12);
        Follower follower4 = new Follower("d", "d", "3", 25);
        Follower follower5 = new Follower("e", "e", "4", 44);

        // create news
        News news1 = new News("Roqui Puig", "Barcelona president frustrated\n " +
                "with Koeman’s management of Riqui Puig", "MONDO");
        News news2 = new News("messi", "Image: Messi, Suarez, Pique, Alba chatting in\n" +
                " tunnel following Barça – Atletico", "ELCHOLO");
        News news3 = new News("SUPER LEAGUE", "REAL MADRID\nBARFELONA\nJUVENTUS", "GOAL");
        News news4 = new News("NEYMAR", "aaaaaaaaaaaaaaaaaaaaaaa\naaaaaaaaaaaaaaaaaa", "AS");
        News news5 = new News("PSG", "bbbbbbbbbbbbbb\nbbbbbbbbbbbbbbbb", "OKOA");

        // add players to clubs
        club1.addPlayer(player1);
        club1.addPlayer(player2);
        club3.addPlayer(player3);
        club3.addPlayer(player4);
        club2.addPlayer(player5);
        club2.addPlayer(player6);
        club4.addPlayer(player7);
        club4.addPlayer(player8);

        //add matches to clubs
        club1.addMatch(match1);
        club1.addMatch(match2);
        club2.addMatch(match3);
        club3.addMatch(match4);
        club3.addMatch(match5);
        club4.addMatch(match6);
        club4.addMatch(match7);

        // follow channels
        follower1.addBeloved(club1.getCLubChannel());
        follower2.addBeloved(club1.getPlayersChannel());
        follower3.addBeloved(club3.getCLubChannel());
        follower4.addBeloved(club3.getMatchesChannel());
        follower5.addBeloved(club3.getMatchesChannel());
        follower2.addBeloved(club2.getPlayersChannel());
        follower2.addBeloved(club1.getMatchesChannel());
        follower3.addBeloved(club3.getPlayersChannel());
        follower3.addBeloved(club3.getMatchesChannel());
        // notify news
        club1.clubNotify(news1);
        club1.playersNotify(news2);
        club1.clubNotify(news3);
        club5.clubNotify(news3);
        club3.clubNotify(news3);
        club2.playersNotify(news4);
        club2.clubNotify(news5);

        System.out.println("***************************************************************");
        // unfollow
        follower1.removeBeloved(club1.getCLubChannel());
        follower2.removeBeloved(club2.getPlayersChannel());

        // notify news
        club1.clubNotify(news1);
        club1.playersNotify(news2);
        club1.clubNotify(news3);
        club5.clubNotify(news3);
        club3.clubNotify(news3);
        club2.playersNotify(news4);
        club2.clubNotify(news5);
    }
}
