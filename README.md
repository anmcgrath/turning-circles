# Turning Circles

- **Preview path** shows where your boat would go if you clicked at the cursor. It's on by default.
- **Current path** shows where your moving boat will go without another click. It follows the selected heading through the turn, then continues straight. It's off by default.

<img width="260" height="251" alt="turning-circles" src="https://github.com/user-attachments/assets/1162ff6c-967b-41e5-b4fa-8c07963ed187" />

Expand either path to enable it and set its outline, fill, and fading independently.
When both headings match, only the current path is drawn. **Show when stopped**
applies to the preview path.

Under **General**, **Number of steps** sets how many ticks ahead both paths show.
You can display boat speed and acceleration even with both paths off.

The estimates don't account for collisions or for slowing down after you lower
your speed or sails. If the plugin misses a steering command, the current path
projects straight ahead from the latest known angle.
