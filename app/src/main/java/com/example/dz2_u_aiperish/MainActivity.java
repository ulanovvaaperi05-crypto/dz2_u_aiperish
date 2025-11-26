package com.example.dz2_u_aiperish;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rv_group;

    private final ArrayList<String> groupList=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rv_group=findViewById(R.id.rv_group);
        loadData();
        GroupAdapter groupAdapter=new GroupAdapter(groupList);
        rv_group.setAdapter(groupAdapter);

    }

    private void loadData() {
        groupList.add("1. Абдыева Акылай");
        groupList.add("2. Авазова Маржона");
        groupList.add("3. Аширбекова Назик");
        groupList.add("4. Ибраимова Айдай");
        groupList.add("5. Ильяс уулу Билал");
        groupList.add("6. Исаков Тилек");
        groupList.add("7. Калыбекова Аэлита");
        groupList.add("8. Кубатова Курманжан");
        groupList.add("9. Кудайбериева Айпери");
        groupList.add("10. Кырбашова Айдана");
        groupList.add("11. Молдогараева Жаркын");
        groupList.add("12. Мухидинов Шахриер");
        groupList.add("13. Райымкулова Аиза");
        groupList.add("14. Рустам кызы Шахризада");
        groupList.add("15. Рысбек кызы Айжамал");
        groupList.add("16. Сайдинова Сыйда");
        groupList.add("17. Салыбаева Аяна");
        groupList.add("18. Сатыбалдиев Ильяз");
        groupList.add("19. Солтонов Дастанбек");
        groupList.add("20. Тагаева Айымкан");
        groupList.add("21. Токтошова Сумая");
        groupList.add("22. Уланова Айпери");
        groupList.add("23. Урманбетова Айдана");
        groupList.add("24. Шукурбаева Жанета");

    }
}