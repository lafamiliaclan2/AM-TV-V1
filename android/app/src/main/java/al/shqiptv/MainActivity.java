package al.shqiptv;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import java.io.*;
import java.util.*;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        List<String> names = new ArrayList<>();
        Map<String, String> urls = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(getAssets().open("kanale.m3u"), "UTF-8"))) {
            String line, name = null;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("#EXTINF")) name = line.substring(line.lastIndexOf(',') + 1);
                else if (name != null && line.startsWith("http")) { names.add(name); urls.put(name, line); name = null; }
            }
        } catch (IOException e) {
            Toast.makeText(this, "Lista s'u hap", Toast.LENGTH_LONG).show();
        }
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setFitsSystemWindows(true);
        EditText search = new EditText(this);
        search.setHint("Kërko kanal");
        search.setSingleLine();
        ListView list = new ListView(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>(names));
        list.setAdapter(adapter);
        list.setOnItemClickListener((p, v, i, id) ->
            startActivity(new Intent(this, PlayerActivity.class).putExtra("url", urls.get(adapter.getItem(i)))));
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int d) {}
            public void afterTextChanged(Editable s) {}
            public void onTextChanged(CharSequence s, int a, int c, int d) { adapter.getFilter().filter(s); }
        });
        box.setBackgroundResource(R.drawable.bg);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.logo);
        box.addView(logo, new LinearLayout.LayoutParams(-1, (int) (140 * getResources().getDisplayMetrics().density)));
        box.addView(search);
        box.addView(list);
        setContentView(box);
    }
}
