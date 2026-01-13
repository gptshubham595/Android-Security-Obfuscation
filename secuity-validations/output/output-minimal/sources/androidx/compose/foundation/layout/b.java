package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.h2;
import i0.k;
import i3.x;
import m.m;
import m.n;
import u3.l;
import v3.o;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ m f98n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar) {
            super(1);
            this.f98n = mVar;
        }

        public final void c(h2 h2Var) {
            throw null;
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            e.b.a(obj);
            c(null);
            return x.f2830a;
        }
    }

    public static final m a(float f5, float f6, float f7, float f8) {
        return new n(f5, f6, f7, f8, null);
    }

    public static final float b(m mVar, s sVar) {
        return sVar == s.f6144m ? mVar.a(sVar) : mVar.d(sVar);
    }

    public static final float c(m mVar, s sVar) {
        return sVar == s.f6144m ? mVar.d(sVar) : mVar.a(sVar);
    }

    public static final k d(k kVar, m mVar) {
        return kVar.e(new PaddingValuesElement(mVar, new a(mVar)));
    }
}
