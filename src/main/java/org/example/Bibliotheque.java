package org.example;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Bibliotheque extends JFrame implements ActionListener, ItemListener {

    private ArrayList<Livre> LIV = new ArrayList<>();
    private Livre livreEdit = null;


    private JTextField tCode = new JTextField();
    private JTextField tTitre = new JTextField();
    private JTextField tAuteur = new JTextField();
    private JTextField tTot = new JTextField();
    private JTextField tDispo = new JTextField();

    private JComboBox<Livre> cbLivres = new JComboBox<>();

    private JRadioButton rTous = new JRadioButton("Tous", true);
    private JRadioButton rEmpruntes = new JRadioButton("Empruntés");

    private JButton bConsulter = new JButton("Consulter");
    private JButton bEmprunter = new JButton("Emprunter");
    private JButton bRendre = new JButton("Rendre");
    private JButton bEditer = new JButton("Éditer");
    private JButton bAjout = new JButton("Ajouter");
    private JButton bSup = new JButton("Supprimer");
    private JButton bQuitter = new JButton("Quitter");

    public Bibliotheque() {

        // Données initiales
        LIV.add(new Livre("1", "Dune", "Herbert", 5, 2));
        LIV.add(new Livre("2", "1984", "Orwell", 3, 3));
        LIV.add(new Livre("3", "Test 0 dispo", "Moi", 2, 0));

        setTitle("Gestion Livres");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pHaut = new JPanel(new GridLayout(5, 2, 5, 5));
        pHaut.add(new JLabel("Code Livre :")); pHaut.add(tCode);
        pHaut.add(new JLabel("Titre :"));      pHaut.add(tTitre);
        pHaut.add(new JLabel("Auteur :"));     pHaut.add(tAuteur);
        pHaut.add(new JLabel("Nb Total :"));   pHaut.add(tTot);
        pHaut.add(new JLabel("Nb Dispo :"));   pHaut.add(tDispo);


        JPanel pCentre = new JPanel();
        ButtonGroup bg = new ButtonGroup();
        bg.add(rTous); bg.add(rEmpruntes);

        pCentre.add(new JLabel("Liste des livres :"));
        pCentre.add(rTous);
        pCentre.add(rEmpruntes);
        pCentre.add(bConsulter);
        pCentre.add(cbLivres);

        JPanel pBas = new JPanel();
        pBas.add(bEmprunter);
        pBas.add(bRendre);


        JPanel pActions = new JPanel();
        pActions.add(bEditer);
        pActions.add(bAjout);
        pActions.add(bSup);
        pActions.add(bQuitter);

        JPanel pGlobal = new JPanel();
        pGlobal.setLayout(new BoxLayout(pGlobal, BoxLayout.Y_AXIS));
        pGlobal.add(pHaut);
        pGlobal.add(pCentre);
        pGlobal.add(pBas);
        pGlobal.add(pActions);

        setContentPane(pGlobal);


        for (JButton b : new JButton[]{bConsulter, bEmprunter, bRendre, bEditer, bAjout, bSup, bQuitter})
            b.addActionListener(this);

        rTous.addItemListener(this);
        rEmpruntes.addItemListener(this);

        updateListe();
    }


    private void updateListe() {
        cbLivres.removeAllItems();
        boolean tous = rTous.isSelected();

        for (Livre l : LIV) {
            if (tous || l.getNbDispo() < l.getNbTotal())
                cbLivres.addItem(l);
        }
    }

    private void cleanFields() {
        tCode.setText("");
        tTitre.setText("");
        tAuteur.setText("");
        tTot.setText("");
        tDispo.setText("");
        livreEdit = null;
    }

    private boolean checkSelection(Livre l) {
        if (l == null) {
            JOptionPane.showMessageDialog(this, "Aucun livre sélectionné", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        Livre l = (Livre) cbLivres.getSelectedItem();

        if (src == bAjout) {
            try {
                String code = tCode.getText();
                String titre = tTitre.getText();
                String auteur = tAuteur.getText();
                int tot = Integer.parseInt(tTot.getText());
                int dis = Integer.parseInt(tDispo.getText());

                if (livreEdit != null) {
                    livreEdit.setCode(code);
                    livreEdit.setTitre(titre);
                    livreEdit.setAuteur(auteur);
                    livreEdit.setNbTotal(tot);
                    livreEdit.setNbDispo(dis);
                    JOptionPane.showMessageDialog(this, "Livre modifié !");
                } else {
                    LIV.add(new Livre(code, titre, auteur, tot, dis));
                    JOptionPane.showMessageDialog(this, "Livre ajouté !");
                }

                cleanFields();
                updateListe();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur de saisie : nombres invalides", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (src == bEditer) {
            if (!checkSelection(l)) return;

            livreEdit = l;
            tCode.setText(l.getCode());
            tTitre.setText(l.getTitre());
            tAuteur.setText(l.getAuteur());
            tTot.setText(String.valueOf(l.getNbTotal()));
            tDispo.setText(String.valueOf(l.getNbDispo()));
        }

        else if (src == bSup) {
            if (!checkSelection(l)) return;

            LIV.remove(l);
            cleanFields();
            updateListe();
        }

        else if (src == bEmprunter) {
            if (!checkSelection(l)) return;

            if (!l.emprunter())
                JOptionPane.showMessageDialog(this, "Aucun exemplaire disponible !", "Attention", JOptionPane.WARNING_MESSAGE);

            updateListe();
            tDispo.setText(String.valueOf(l.getNbDispo()));
        }

        else if (src == bRendre) {
            if (!checkSelection(l)) return;

            if (!l.rendre())
                JOptionPane.showMessageDialog(this, "Tous les exemplaires sont déjà disponibles.", "Attention", JOptionPane.WARNING_MESSAGE);

            updateListe();
            tDispo.setText(String.valueOf(l.getNbDispo()));
        }

        else if (src == bConsulter) {
            updateListe();
        }

        else if (src == bQuitter) {
            System.exit(0);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        updateListe();
    }

    public static void main(String[] args) {
        new Bibliotheque().setVisible(true);
    }
}

