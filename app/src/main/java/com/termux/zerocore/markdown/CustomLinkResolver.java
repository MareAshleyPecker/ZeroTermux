package com.termux.zerocore.markdown;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.annotation.NonNull;
import io.noties.markwon.LinkResolver;

public class CustomLinkResolver implements LinkResolver {

    private final Context context;

    public CustomLinkResolver(@NonNull Context context) {
        this.context = context;
    }

    @Override
    public void resolve(@NonNull View view, @NonNull String link) {
        if (link.startsWith("http://") || link.startsWith("https://")) {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
            if (context instanceof Activity) {
                context.startActivity(intent);
            } else {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        }
    }
}
