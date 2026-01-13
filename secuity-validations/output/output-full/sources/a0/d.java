package a0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final o[] f8d;

    /* renamed from: e, reason: collision with root package name */
    public int f9e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10f = true;

    public d(n nVar, o[] oVarArr) {
        this.f8d = oVarArr;
        oVarArr[0].a(nVar.f29d, Integer.bitCount(nVar.f26a) * 2, 0);
        this.f9e = 0;
        a();
    }

    public final void a() {
        int i4 = this.f9e;
        o[] oVarArr = this.f8d;
        o oVar = oVarArr[i4];
        if (oVar.f32f < oVar.f31e) {
            return;
        }
        while (-1 < i4) {
            int iB = b(i4);
            if (iB == -1) {
                o oVar2 = oVarArr[i4];
                int i5 = oVar2.f32f;
                Object[] objArr = oVar2.f30d;
                if (i5 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f32f = i5 + 1;
                    iB = b(i4);
                }
            }
            if (iB != -1) {
                this.f9e = iB;
                return;
            }
            if (i4 > 0) {
                o oVar3 = oVarArr[i4 - 1];
                int i6 = oVar3.f32f;
                int length2 = oVar3.f30d.length;
                oVar3.f32f = i6 + 1;
            }
            oVarArr[i4].a(n.f25e.f29d, 0, 0);
            i4--;
        }
        this.f10f = false;
    }

    public final int b(int i4) {
        o[] oVarArr = this.f8d;
        o oVar = oVarArr[i4];
        int i5 = oVar.f32f;
        if (i5 < oVar.f31e) {
            return i4;
        }
        Object[] objArr = oVar.f30d;
        if (i5 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i5];
        p3.g.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i4 == 6) {
            o oVar2 = oVarArr[i4 + 1];
            Object[] objArr2 = nVar.f29d;
            oVar2.a(objArr2, objArr2.length, 0);
        } else {
            oVarArr[i4 + 1].a(nVar.f29d, Integer.bitCount(nVar.f26a) * 2, 0);
        }
        return b(i4 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10f;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f10f) {
            throw new NoSuchElementException();
        }
        Object next = this.f8d[this.f9e].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
