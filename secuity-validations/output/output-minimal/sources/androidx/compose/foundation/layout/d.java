package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.WrapContentElement;
import i0.d;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final FillElement f102a;

    /* renamed from: b, reason: collision with root package name */
    private static final FillElement f103b;

    /* renamed from: c, reason: collision with root package name */
    private static final FillElement f104c;

    /* renamed from: d, reason: collision with root package name */
    private static final WrapContentElement f105d;

    /* renamed from: e, reason: collision with root package name */
    private static final WrapContentElement f106e;

    /* renamed from: f, reason: collision with root package name */
    private static final WrapContentElement f107f;

    /* renamed from: g, reason: collision with root package name */
    private static final WrapContentElement f108g;

    /* renamed from: h, reason: collision with root package name */
    private static final WrapContentElement f109h;

    /* renamed from: i, reason: collision with root package name */
    private static final WrapContentElement f110i;

    static {
        FillElement.a aVar = FillElement.f82e;
        f102a = aVar.c(1.0f);
        f103b = aVar.a(1.0f);
        f104c = aVar.b(1.0f);
        WrapContentElement.a aVar2 = WrapContentElement.f88g;
        d.a aVar3 = i0.d.f2704a;
        f105d = aVar2.c(aVar3.f(), false);
        f106e = aVar2.c(aVar3.i(), false);
        f107f = aVar2.a(aVar3.h(), false);
        f108g = aVar2.a(aVar3.j(), false);
        f109h = aVar2.b(aVar3.d(), false);
        f110i = aVar2.b(aVar3.m(), false);
    }

    public static final k a(k kVar, float f5) {
        return kVar.e(f5 == 1.0f ? f104c : FillElement.f82e.b(f5));
    }

    public static /* synthetic */ k b(k kVar, float f5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f5 = 1.0f;
        }
        return a(kVar, f5);
    }
}
