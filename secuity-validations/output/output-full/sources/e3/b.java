package e3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class b implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1116d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f1117e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f1118f;

    public b(Object[] objArr) {
        p3.g.e(objArr, "array");
        this.f1118f = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1116d) {
            case 0:
                if (this.f1117e < ((e) this.f1118f).a()) {
                }
                break;
            default:
                if (this.f1117e < ((Object[]) this.f1118f).length) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1116d) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                e eVar = (e) this.f1118f;
                int i4 = this.f1117e;
                this.f1117e = i4 + 1;
                return eVar.get(i4);
            default:
                try {
                    Object[] objArr = (Object[]) this.f1118f;
                    int i5 = this.f1117e;
                    this.f1117e = i5 + 1;
                    return objArr[i5];
                } catch (ArrayIndexOutOfBoundsException e4) {
                    this.f1117e--;
                    throw new NoSuchElementException(e4.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1116d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(e eVar) {
        this.f1118f = eVar;
    }
}
