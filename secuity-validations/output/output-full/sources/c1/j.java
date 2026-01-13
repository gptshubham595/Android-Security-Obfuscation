package c1;

import android.content.ClipboardManager;
import android.content.Context;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final ClipboardManager f725a;

    public j(Context context) {
        Object systemService = context.getSystemService("clipboard");
        p3.g.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f725a = (ClipboardManager) systemService;
    }
}
