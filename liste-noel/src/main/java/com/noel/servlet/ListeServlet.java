package com.noel.servlet;

import com.noel.model.Cadeau;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/liste")
public class ListeServlet extends HttpServlet {

    private static final List<Cadeau> CADEAUX = new ArrayList<>();

    static {
        CADEAUX.add(new Cadeau(1, "Lego SAURON", "Buste en Lego", "https://www.lego.com/fr-fr/product/the-lord-of-the-rings-saurons-helmet-11373", 74.99));
        CADEAUX.add(new Cadeau(2, "Pantalon de costume", "Bien coupé et large", "https://www.cos.com/fr-fr/men/menswear/trousers/relaxed-fit/wideleg/product/pleated-cotton-relaxed-fit-wide-leg-trousers-black-1294676008", 99.00));
        CADEAUX.add(new Cadeau(3, "Tapis de souris", "De préférence qui prend tout le bureau", "https://www.logitechg.com/fr-fr/shop/p/g840-cloth-xl-gaming-mouse-pad.943-000778?utm_source=Google&utm_medium=Paid-Search&utm_campaign=DEPT_FY27_Q3_FRA_GA_B2C_Gaming-Unbranded-Search-and-Shopping_Google_CVR_na&gclsrc=aw.ds&gad_source=1&gad_campaignid=22935250724&gbraid=0AAAAADDQ2OwSnbPfz7KRe6euOiEpNX1a-&gclid=Cj0KCQiA_bnYBhDcARIsANd3ZIqm_6F-pG_OmTkAZQleV5G1KSaKNRCUUNwn2eqYEmUtSm_jj0JLlSsaAtSHEALw_wcB", 39.99));
        CADEAUX.add(new Cadeau(4, "Des bottes pour hommes", "Un truc un peu cow-boy(j'ai pas encore de ref)", "https://fr.pinterest.com/pin/967570301218539912/", 0.00));
        CADEAUX.add(new Cadeau(5, "Mocassin de ville", "Un truc qui fait plus de tout les jours(en rouge)", "https://fr.pinterest.com/pin/ATTbbotk0I4orDfVrS8dnvpCO4SzGi3PyWOVDHGYDxiv_uze92DWDMF-CvJSe18rV2-RWpLrzn6JpFcB-02FSrY/visual-search/?cropSource=5&entrypoint=long_press&q=mocassins", 0.00));
        CADEAUX.add(new Cadeau(6, "Sac à dos de trail", "Un truc pour courir", "https://www.decathlon.fr/tous-les-sports/trail-running/accessoires-trail-court?pdt-highlight=312059&vc=c382c71m8607680&utm_source=google&utm_medium=cpc&utm_campaign=fr_ct-shopp_t-perf_260120-aw_ts-gen_f-cv_o-roas_spu-ath_pt-pb_xx-shopping-hm-running-mp_&utm_term=yy-shopping-hm-running-mp_running_running-route_sac-a-eau&utm_id=19572913872-200381884228&gad_source=1&gad_campaignid=19572913872&gbraid=0AAAAADonRCYpxHCZK5WQDPD5Jguz6QxEN&gclid=Cj0KCQiA_bnYBhDcARIsANd3ZIrbmeeMwDJWBm-hd2QZCEnFZ3TYMV6i0VIuI_4sYtu0Lz9V3KkJRwkaApuKEALw_wcB", 39.99));
        CADEAUX.add(new Cadeau(7, "sac à bandoulière", "Un sac pour tout les jours", "https://fr.pinterest.com/pin/632966922668178509/", 0.00 ));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("cadeaux", CADEAUX);
        request.getRequestDispatcher("/WEB-INF/views/liste.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("cadeauId");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            basculerReservation(id);
        }

        // Pattern Post-Redirect-Get pour éviter de renvoyer le formulaire en actualisant
        response.sendRedirect(request.getContextPath() + "/liste");
    }

    private synchronized void basculerReservation(int id) {
        for (int i = 0; i < CADEAUX.size(); i++) {
            Cadeau cadeau = CADEAUX.get(i);
            if (cadeau.getId() == id) {
                cadeau.setReserve(!cadeau.isReserve());
                break;
            }
        }
    }
}