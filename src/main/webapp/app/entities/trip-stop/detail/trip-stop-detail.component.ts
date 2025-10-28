import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatePipe } from 'app/shared/date';
import { ITripStop } from '../trip-stop.model';

@Component({
  selector: 'jhi-trip-stop-detail',
  templateUrl: './trip-stop-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatePipe],
})
export class TripStopDetailComponent {
  tripStop = input<ITripStop | null>(null);

  previousState(): void {
    window.history.back();
  }
}
