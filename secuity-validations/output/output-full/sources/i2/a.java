package i2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final int f1739d;

    /* renamed from: e, reason: collision with root package name */
    public final g f1740e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1741f;

    public a(int i4, g gVar, int i5) {
        this.f1739d = i4;
        this.f1740e = gVar;
        this.f1741f = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1739d);
        this.f1740e.f1749a.performAction(this.f1741f, bundle);
    }
}
