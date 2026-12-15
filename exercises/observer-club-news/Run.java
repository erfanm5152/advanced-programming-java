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
        AdaptedPlayer player1 = new AdaptedPlayer("LIONEL", "MESSI", "1234", 33);
        AdaptedPlayer player2 = new AdaptedPlayer("ANTOINE", "GRIEZMANN", "5678", 30);
        AdaptedPlayer player3 = new AdaptedPlayer("CRISTIANO", "RONALDO", "8910", 36);
        AdaptedPlayer player4 = new AdaptedPlayer("GIANLUIGI", "BUFFON", "1113", 40);
        AdaptedPlayer player5 = new AdaptedPlayer("NEYMAR", "JUNIOR", "1112", 30);
        AdaptedPlayer player6 = new AdaptedPlayer("ANGEL", "DI MARIA", "1114", 33);
        AdaptedPlayer player7 = new AdaptedPlayer("MOHAMED", "SALAH", "1115", 29);
        AdaptedPlayer player8 = new AdaptedPlayer("SADIO", "MANE", "1116", 29);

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

        //follow observables
        follower1.addBeloved(club1);
        follower2.addBeloved(player1);
        follower3.addBeloved(club3);
        follower4.addBeloved(match1);
        follower5.addBeloved(match1);
        club2.followPlayers(follower2);
        club1.followMatches(follower2);
        club3.followPlayers(follower3);
        club3.followMatches(follower3);


        // notify news
        club1.notify(news1);
        player1.notify(news2);
        club1.notify(news3);
        club5.notify(news3);
        club3.notify(news3);
        player5.notify(news4);
        club2.notify(news5);

        System.out.println("**************************************************");
        // unfollow
        follower1.removeBeloved(club1);
        follower2.removeBeloved(player5);

        // notify news
        club1.notify(news1);
        player1.notify(news2);
        club1.notify(news3);
        club5.notify(news3);
        club3.notify(news3);
        player5.notify(news4);
        club2.notify(news5);
    }
}
