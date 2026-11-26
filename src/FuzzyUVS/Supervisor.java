package FuzzyUVS;

import Components.Condition;
import Components.PetriNet;
import Components.PetriTransition;
import DataObjects.DataFuzzy;
import DataObjects.DataInteger;
import DataObjects.DataTransfer;
import DataOnly.Fuzzy;
import DataOnly.TransferOperation;
import Enumerations.TransitionCondition;

public class Supervisor {
    public static void main(String[] args) {
        //Main petri net declaration for Supervisor
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Supervisor";
        pn.NetworkPort = 1088;

        //input places
        DataFuzzy f1 = new DataFuzzy();
        f1.SetName("F1");
        pn.PlaceList.add(f1);

        DataFuzzy f2 = new DataFuzzy();
        f2.SetName("F2");
        pn.PlaceList.add(f2);

        DataFuzzy f3 = new DataFuzzy();
        f3.SetName("F3");
        pn.PlaceList.add(f3);

        DataFuzzy f4 = new DataFuzzy();
        f4.SetName("F4");
        pn.PlaceList.add(f4);

        //Integer Places
        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        pn.PlaceList.add(d4);

        //Transfer Places
        DataTransfer op1 = new DataTransfer();
        op1.SetName("op1");
        op1.Value = new TransferOperation("localhost", "1087", "d1");
        pn.PlaceList.add(op1);

        DataTransfer op2 = new DataTransfer();
        op2.SetName("op2");
        op2.Value = new TransferOperation("localhost", "1087", "d2");
        pn.PlaceList.add(op2);

        DataTransfer op3 = new DataTransfer();
        op3.SetName("op3");
        op3.Value = new TransferOperation("localhost", "1087", "d3");
        pn.PlaceList.add(op3);

        DataTransfer op4 = new DataTransfer();
        op4.SetName("op1");
        op4.Value = new TransferOperation("localhost", "1087", "d4");
        pn.PlaceList.add(op4);

        //Constant Places
        DataInteger eight = new DataInteger();
        eight.SetName("8");
        eight.SetValue(8);
        pn.ConstantPlaceList.add(eight);

        DataInteger six = new DataInteger();
        six.SetName("6");
        six.SetValue(6);
        pn.ConstantPlaceList.add(six);

        DataInteger four= new DataInteger();
        four.SetName("4");
        four.SetValue(4);
        pn.ConstantPlaceList.add(four);

        DataInteger five = new DataInteger();
        five.SetName("5");
        five.SetValue(8);
        pn.ConstantPlaceList.add(five);

        DataInteger two = new DataInteger();
        two.SetName("2");
        two.SetValue(2);
        pn.ConstantPlaceList.add(two);

        DataFuzzy pl = new DataFuzzy();
        pl.SetName("PL");
        pl.SetValue(new Fuzzy(1.0F));
        pn.ConstantPlaceList.add(pl);

        //Transitions
        //t_send ----------------------------------
        PetriTransition t_send = new PetriTransition(pn);
        t_send.TransitionName = "T_Send";
        t_send.InputPlaceName.add("F1");
        t_send.InputPlaceName.add("F2");
        t_send.InputPlaceName.add("F3");
        t_send.InputPlaceName.add("F4");

        //TO DO: complete the transition
    }
}
