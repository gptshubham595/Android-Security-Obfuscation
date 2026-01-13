package j2;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import b.t;
import h2.h;
import h2.m;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f1838a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1839b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public c2.b f1840c;

    /* renamed from: d, reason: collision with root package name */
    public c2.b f1841d;

    /* renamed from: e, reason: collision with root package name */
    public int f1842e;

    public g(ViewGroup viewGroup) {
        c2.b bVar = c2.b.f972e;
        this.f1840c = bVar;
        this.f1841d = bVar;
        Drawable background = viewGroup.getBackground();
        this.f1842e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        e eVar = new e(this, viewGroup.getContext(), viewGroup);
        this.f1838a = eVar;
        eVar.setWillNotDraw(true);
        t tVar = new t(this);
        int i4 = m.f1406a;
        h.b(eVar, tVar);
        m.a(eVar, new f(this));
        viewGroup.addView(eVar, 0);
    }
}
