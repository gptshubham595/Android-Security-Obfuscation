package l2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: m, reason: collision with root package name */
    private final int f3394m;

    /* renamed from: n, reason: collision with root package name */
    private final v f3395n;

    /* renamed from: o, reason: collision with root package name */
    private final int f3396o;

    public a(int i5, v vVar, int i6) {
        this.f3394m = i5;
        this.f3395n = vVar;
        this.f3396o = i6;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3394m);
        this.f3395n.b0(this.f3396o, bundle);
    }
}
