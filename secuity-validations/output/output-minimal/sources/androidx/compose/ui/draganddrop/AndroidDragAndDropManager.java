package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import android.view.View;
import d1.u0;
import i.b;
import i0.k;
import java.util.Iterator;
import l0.c;
import l0.d;
import l0.f;
import u3.q;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class AndroidDragAndDropManager implements View.OnDragListener, c {

    /* renamed from: a, reason: collision with root package name */
    private final q f155a;

    /* renamed from: b, reason: collision with root package name */
    private final d f156b = new d(null, null, 3, null);

    /* renamed from: c, reason: collision with root package name */
    private final b f157c = new b(0, 1, null);

    /* renamed from: d, reason: collision with root package name */
    private final k f158d = new u0() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
        public boolean equals(Object obj) {
            return obj == this;
        }

        @Override // d1.u0
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public d f() {
            return this.f159b.f156b;
        }

        public int hashCode() {
            return this.f159b.f156b.hashCode();
        }

        @Override // d1.u0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(d dVar) {
        }
    };

    public AndroidDragAndDropManager(q qVar) {
        this.f155a = qVar;
    }

    @Override // l0.c
    public boolean a(f fVar) {
        return this.f157c.contains(fVar);
    }

    @Override // l0.c
    public void b(f fVar) {
        this.f157c.add(fVar);
    }

    public k d() {
        return this.f158d;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        l0.b bVar = new l0.b(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zW1 = this.f156b.w1(bVar);
                Iterator<E> it = this.f157c.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).d0(bVar);
                }
                break;
            case 2:
                this.f156b.k0(bVar);
                break;
            case 4:
                this.f156b.Q(bVar);
                this.f157c.clear();
                break;
            case 5:
                this.f156b.u0(bVar);
                break;
            case 6:
                this.f156b.c0(bVar);
                break;
        }
        return false;
    }
}
