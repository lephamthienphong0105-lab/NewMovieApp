import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class HorizontalSpaceItemDecoration(
    private val space1: Int,
    private val space2: Int,
    private val defaultSpace: Int
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect, view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        with(outRect) {
            when (parent.getChildAdapterPosition(view)) {
                0 -> right = space1
                1 -> right = space2
                else -> right = defaultSpace
            }
        }
    }
}