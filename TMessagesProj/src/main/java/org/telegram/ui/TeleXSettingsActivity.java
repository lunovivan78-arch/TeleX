
package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Switch;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public class TeleXSettingsActivity extends BaseFragment {

    private TextView title;
    private TextView description;

    private static final String PREFS = "telex_settings";
    private static final String KEY_PURPLE = "purple_accent";
    private static final String KEY_SECONDS = "show_seconds";

    @Override
    public View createView(Context context) {

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("TeleX");

        actionBar.setActionBarMenuOnItemClick(
            new ActionBar.ActionBarMenuOnItemClick() {
                @Override
                public void onItemClick(int id) {
                    if (id == -1) {
                        finishFragment();
                    }
                }
            }
        );

        SharedPreferences preferences =
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        boolean secondsEnabled =
    preferences.getBoolean(KEY_SECONDS, false);
        boolean purpleEnabled =
    preferences.getBoolean(KEY_PURPLE, true);
        
        FrameLayout content = new FrameLayout(context);
        content.setBackgroundColor(
            Theme.getColor(Theme.key_windowBackgroundGray)
        );

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(
            AndroidUtilities.dp(20),
            AndroidUtilities.dp(30),
            AndroidUtilities.dp(20),
            AndroidUtilities.dp(20)
        );

        title = new TextView(context);
        title.setText("Ласкаво просимо до TeleX!");
        title.setTextSize(20);
        layout.addView(title);

        description = new TextView(context);
        description.setText(
            "Тут будуть налаштування та функції мода TeleX."
        );
        description.setTextSize(15);

        LinearLayout.LayoutParams descriptionParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        descriptionParams.topMargin = AndroidUtilities.dp(12);
        layout.addView(description, descriptionParams);

        Switch purpleSwitch = new Switch(context);
        purpleSwitch.setText("Фіолетове оформлення TeleX");
        purpleSwitch.setTextSize(16);
        purpleSwitch.setChecked(purpleEnabled);

        LinearLayout.LayoutParams switchParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        switchParams.topMargin = AndroidUtilities.dp(24);
        layout.addView(purpleSwitch, switchParams);

        updateAccent(purpleEnabled);

        purpleSwitch.setOnCheckedChangeListener(
            new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(
                    CompoundButton button,
                    boolean checked
                ) {
                    preferences.edit()
                        .putBoolean(KEY_PURPLE, checked)
                        .apply();

                    updateAccent(checked);
                }
            }
        );
        Switch ghostSwitch = new Switch(context);
ghostSwitch.setText("Режим привида");
ghostSwitch.setTextSize(16);

boolean ghostEnabled = preferences.getBoolean("ghost_mode", false);
ghostSwitch.setChecked(ghostEnabled);

LinearLayout.LayoutParams ghostParams =
        new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

ghostParams.setMargins(
        AndroidUtilities.dp(16),
        AndroidUtilities.dp(12),
        AndroidUtilities.dp(16),
        AndroidUtilities.dp(12)
);

layout.addView(ghostSwitch, ghostParams);

ghostSwitch.setOnCheckedChangeListener(
        new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(
                    CompoundButton button,
                    boolean checked
            ) {
                preferences.edit()
                        .putBoolean("ghost_mode", checked)
                        .apply();
            }
        }
);

        LinearLayout.LayoutParams secondsParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        secondsParams.topMargin = AndroidUtilities.dp(20);
        Switch secondsSwitch = new Switch(context);
secondsSwitch.setText("Показувати секунди");
secondsSwitch.setTextSize(16);

boolean secondsEnabled =
        preferences.getBoolean("show_seconds", false);

secondsSwitch.setChecked(secondsEnabled);
        layout.addView(secondsSwitch, secondsParams);

        secondsSwitch.setOnCheckedChangeListener(
            new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(
                    CompoundButton button,
                    boolean checked
                ) {
                    preferences.edit()
                        .putBoolean(KEY_SECONDS, checked)
                        .apply();
                }
            }
        );
        content.addView(
            layout,
            LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT,
                LayoutHelper.WRAP_CONTENT
            )
        );

        fragmentView = content;
        return fragmentView;
    }

    private void updateAccent(boolean enabled) {
        int accentColor = enabled
            ? Color.rgb(115, 87, 200)
            : Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);

        title.setTextColor(accentColor);
        description.setTextColor(
            Theme.getColor(Theme.key_windowBackgroundWhiteGrayText)
        );
    }
}
