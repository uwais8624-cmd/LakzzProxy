
package com.lakzz.proxy;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.rgb(5, 12, 28));

        TextView title = new TextView(this);
        title.setText("LAKZZPROXY");
        title.setTextSize(30);
        title.setTextColor(Color.CYAN);
        layout.addView(title);

        EditText key = new EditText(this);
        key.setHint("Masukkan Owner Key");
        key.setSingleLine(true);
        layout.addView(key);

        Button login = new Button(this);
        login.setText("LOGIN");
        layout.addView(login);

        login.setOnClickListener(v -> {
            if (key.getText().toString().equals("LAKZZ-OWNER-2026")) {
                dashboard();
            } else {
                Toast.makeText(this, "Owner Key salah", Toast.LENGTH_SHORT).show();
            }
        });

        setContentView(layout);
    }

    void dashboard() {
        layout.removeAllViews();

        TextView title = new TextView(this);
        title.setText("LAKZZPROXY DASHBOARD");
        title.setTextColor(Color.CYAN);
        title.setTextSize(23);
        layout.addView(title);

        EditText host = new EditText(this);
        host.setHint("Proxy Host");
        host.setText("proxy.lakzz.com");
        layout.addView(host);

        EditText port = new EditText(this);
        port.setHint("Port");
        port.setText("1080");
        layout.addView(port);

        Spinner protocol = new Spinner(this);
        protocol.setAdapter(new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            new String[]{"SOCKS5", "HTTP"}
        ));
        layout.addView(protocol);

        Button connect = new Button(this);
        connect.setText("CONNECT VPN");
        layout.addView(connect);

        connect.setOnClickListener(v ->
            Toast.makeText(this,
                "VPN belum dikonfigurasi. Server perlu diuji.",
                Toast.LENGTH_LONG).show()
        );
    }
}
