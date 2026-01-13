package a0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: g, reason: collision with root package name */
    public final d0.i f11g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13i;

    /* renamed from: j, reason: collision with root package name */
    public int f14j;

    public e(d0.i iVar, o[] oVarArr) {
        super(iVar.f1026e, oVarArr);
        this.f11g = iVar;
        this.f14j = iVar.f1028g;
    }

    public final void c(int i4, n nVar, Object obj, int i5) {
        int i6 = i5 * 5;
        o[] oVarArr = this.f8d;
        if (i6 <= 30) {
            int iV = 1 << a.a.v(i4, i6);
            if (nVar.h(iV)) {
                oVarArr[i5].a(nVar.f29d, Integer.bitCount(nVar.f26a) * 2, nVar.f(iV));
                this.f9e = i5;
                return;
            } else {
                int iT = nVar.t(iV);
                n nVarS = nVar.s(iT);
                oVarArr[i5].a(nVar.f29d, Integer.bitCount(nVar.f26a) * 2, iT);
                c(i4, nVarS, obj, i5 + 1);
                return;
            }
        }
        o oVar = oVarArr[i5];
        Object[] objArr = nVar.f29d;
        oVar.a(objArr, objArr.length, 0);
        while (true) {
            o oVar2 = oVarArr[i5];
            if (p3.g.a(oVar2.f30d[oVar2.f32f], obj)) {
                this.f9e = i5;
                return;
            } else {
                oVarArr[i5].f32f += 2;
            }
        }
    }

    @Override // a0.d, java.util.Iterator
    public final Object next() {
        if (this.f11g.f1028g != this.f14j) {
            throw new ConcurrentModificationException();
        }
        if (!this.f10f) {
            throw new NoSuchElementException();
        }
        o oVar = this.f8d[this.f9e];
        this.f12h = oVar.f30d[oVar.f32f];
        this.f13i = true;
        return super.next();
    }

    @Override // a0.d, java.util.Iterator
    public final void remove() {
        if (!this.f13i) {
            throw new IllegalStateException();
        }
        boolean z4 = this.f10f;
        d0.i iVar = this.f11g;
        if (!z4) {
            p3.q.a(iVar).remove(this.f12h);
        } else {
            if (!z4) {
                throw new NoSuchElementException();
            }
            o oVar = this.f8d[this.f9e];
            Object obj = oVar.f30d[oVar.f32f];
            p3.q.a(iVar).remove(this.f12h);
            c(obj != null ? obj.hashCode() : 0, iVar.f1026e, obj, 0);
        }
        this.f12h = null;
        this.f13i = false;
        this.f14j = iVar.f1028g;
    }
}
