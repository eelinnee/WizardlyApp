package org.test.wizardlyapp.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.test.wizardlyapp.activities.FilmsActivity;
import org.test.wizardlyapp.activities.GryffindorActivity;
import org.test.wizardlyapp.activities.HufflepuffActivity;
import org.test.mysuperapp.R;
import org.test.wizardlyapp.activities.RavenclawActivity;
import org.test.wizardlyapp.activities.SlytherinActivity;
import org.test.wizardlyapp.activities.SpellsActivity;

public class MPageFragment extends Fragment implements View.OnClickListener {

    private CardView cardGryffindor, cardSlytherin, cardHufflepuff,
            cardRavenclaw, cardSpells, cardBooks;

    public MPageFragment() {
    }

    public static MPageFragment newInstance(String param1, String param2) {
        MPageFragment fragment = new MPageFragment();
        Bundle args = new Bundle();
        args.putString("param1", param1);
        args.putString("param2", param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mpage, container, false);

        // Инициализация CardViews
        cardGryffindor = view.findViewById(R.id.card_gryff);
        cardSlytherin = view.findViewById(R.id.card_slyth);
        cardHufflepuff = view.findViewById(R.id.card_huffl);
        cardRavenclaw = view.findViewById(R.id.card_raven);
        cardSpells = view.findViewById(R.id.spells);
        cardBooks = view.findViewById(R.id.card_book);


        // Обработчик кликов
        cardGryffindor.setOnClickListener(this);
        cardSlytherin.setOnClickListener(this);
        cardHufflepuff.setOnClickListener(this);
        cardRavenclaw.setOnClickListener(this);
        cardSpells.setOnClickListener(this);
        cardBooks.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View view) {
        Intent intent;
        int id = view.getId();
        if (id == R.id.card_gryff) {
            intent = new Intent(getActivity(), GryffindorActivity.class);
            startActivity(intent);
        } else if (id == R.id.card_slyth) {
            intent = new Intent(getActivity(), SlytherinActivity.class);
            startActivity(intent);
        } else if (id == R.id.card_huffl) {
            intent = new Intent(getActivity(), HufflepuffActivity.class);
            startActivity(intent);
        } else if (id == R.id.card_raven) {
            intent = new Intent(getActivity(), RavenclawActivity.class);
            startActivity(intent);
        } else if (id == R.id.card_book) {
            intent = new Intent(getActivity(), FilmsActivity.class);
            startActivity(intent);
        } else if (id == R.id.spells) {
            intent = new Intent(getActivity(), SpellsActivity.class);
            startActivity(intent);
        }
    }
}
