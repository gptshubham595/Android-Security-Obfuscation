package u1;

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class l extends ClickableSpan {

    /* renamed from: m, reason: collision with root package name */
    private final n1.i f5120m;

    public l(n1.i iVar) {
        this.f5120m = iVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f5120m.a();
    }
}
